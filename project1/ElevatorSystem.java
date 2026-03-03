import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

class ElevatorConfig {
    static final int MAX_FLOOR = 10;
    static final int MIN_FLOOR = 0;
    static final int NUM_ELEVATORS = 3;
    static final int FLOOR_TRAVEL_TIME_MS = 1000;
    static final int DOOR_OPERATION_TIME_MS = 1000;
    static final int REQUEST_GENERATION_INTERVAL_MS = 3000;
    static final int DISTANCE_WEIGHT = 1;
    static final int QUEUE_PENALTY_WEIGHT = 10;
}

enum Direction {
    UP, DOWN, IDLE;
    
    public static Direction getDirection(int current, int target) {
        if (target > current) return UP;
        if (target < current) return DOWN;
        return IDLE;
    }
}

enum ElevatorState {
    IDLE, MOVING, DOORS_OPEN
}

class InvalidFloorException extends Exception {
    public InvalidFloorException(String message) {
        super(message);
    }
}

//  REQUEST CLASS
class Request {
    private final int sourceFloor;
    private final int destinationFloor;
    private final long timestamp;
    private final Direction direction;

    public Request(int source, int destination) {
        this.sourceFloor = source;
        this.destinationFloor = destination;
        this.timestamp = System.currentTimeMillis();
        this.direction = Direction.getDirection(source, destination);
    }

    public int getSourceFloor() { return sourceFloor; }
    public int getDestinationFloor() { return destinationFloor; }
    public long getTimestamp() { return timestamp; }
    public Direction getDirection() { return direction; }

    @Override
    public String toString() {
        return String.format("Request[F%d->F%d, %s]", sourceFloor, destinationFloor, direction);
    }
}

// INTERFACE 
interface Transportable {
    void move(int destinationFloor) throws InterruptedException;
    int getCurrentFloor();
    Direction getCurrentDirection();
    ElevatorState getElevatorState();
}

//  ELEVATOR METRICS (Statistics Tracking)
class ElevatorMetrics {
    private final AtomicInteger totalRequestsServed = new AtomicInteger(0);
    private final AtomicInteger totalFloorsTraversed = new AtomicInteger(0);
    private long totalWaitTime = 0;

    public void recordRequest(long waitTime, int floorsTraversed) {
        totalRequestsServed.incrementAndGet();
        totalFloorsTraversed.addAndGet(floorsTraversed);
        synchronized (this) {
            totalWaitTime += waitTime;
        }
    }

    public int getRequestsServed() { return totalRequestsServed.get(); }
    public int getFloorsTraversed() { return totalFloorsTraversed.get(); }
    public synchronized long getAverageWaitTime() {
        int requests = totalRequestsServed.get();
        return requests > 0 ? totalWaitTime / requests : 0;
    }
}

// IMPROVED ELEVATOR CLASS
class Elevator extends Thread implements Transportable {
    private final int id;
    private volatile int currentFloor;
    private volatile Direction currentDirection;
    private volatile ElevatorState state;
    private final BlockingQueue<Request> requestQueue;
    private volatile boolean isRunning;
    private final ElevatorMetrics metrics;

    public Elevator(int id) {
        this.id = id;
        this.currentFloor = ElevatorConfig.MIN_FLOOR;
        this.currentDirection = Direction.IDLE;
        this.state = ElevatorState.IDLE;
        this.requestQueue = new LinkedBlockingQueue<>();
        this.isRunning = true;
        this.metrics = new ElevatorMetrics();
        this.setName("Elevator-" + id);
    }

    public void addRequest(Request request) {
        try {
            requestQueue.put(request);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("[Elevator " + id + "] Failed to add request");
        }
    }

    public int getRequestCount() {
        return requestQueue.size();
    }

    public int getIdNum() { return id; }
    
    @Override
    public int getCurrentFloor() { return currentFloor; }
    
    @Override
    public Direction getCurrentDirection() { return currentDirection; }
    
    @Override
    public ElevatorState getElevatorState() { return state; }
    
    public ElevatorMetrics getMetrics() { return metrics; }

    @Override
    public void run() {
        System.out.println("[Elevator " + id + "] Started and ready");
        
        while (isRunning) {
            try {
                // Blocks until a request is available
                Request req = requestQueue.poll(5, TimeUnit.SECONDS);
                
                if (req != null) {
                    processRequest(req);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("[Elevator " + id + "] Shutting down");
                break;
            }
        }
    }

    private void processRequest(Request req) throws InterruptedException {
        long waitTime = System.currentTimeMillis() - req.getTimestamp();
        int startFloor = currentFloor;
        
        System.out.println(">> [Elevator " + id + "] Processing " + req);
        
        // Move to pickup location
        if (currentFloor != req.getSourceFloor()) {
            move(req.getSourceFloor());
        }
        
        // Pickup passenger
        openDoors("Picking up passenger");
        
        // Move to destination
        move(req.getDestinationFloor());
        
        // Drop off passenger
        openDoors("Dropping off passenger");
        
        int floorsTraversed = Math.abs(currentFloor - startFloor);
        metrics.recordRequest(waitTime, floorsTraversed);
        
        state = ElevatorState.IDLE;
        currentDirection = Direction.IDLE;
        System.out.println("<< [Elevator " + id + "] IDLE at Floor " + currentFloor + " (Queue: " + requestQueue.size() + ")");
    }

    private void openDoors(String action) throws InterruptedException {
        state = ElevatorState.DOORS_OPEN;
        System.out.println("   [Elevator " + id + "] Doors OPEN at Floor " + currentFloor + " - " + action);
        Thread.sleep(ElevatorConfig.DOOR_OPERATION_TIME_MS);
        System.out.println("   [Elevator " + id + "] Doors CLOSED");
    }

    @Override
    public void move(int destinationFloor) throws InterruptedException {
        if (currentFloor == destinationFloor) return;
        
        state = ElevatorState.MOVING;
        currentDirection = Direction.getDirection(currentFloor, destinationFloor);
        
        System.out.println("   [Elevator " + id + "] Moving " + currentDirection + " from Floor " + currentFloor + " to Floor " + destinationFloor);
        
        while (currentFloor != destinationFloor) {
            Thread.sleep(ElevatorConfig.FLOOR_TRAVEL_TIME_MS);
            currentFloor += (currentDirection == Direction.UP) ? 1 : -1;
            System.out.println("   [Elevator " + id + "] --> Floor " + currentFloor);
        }
    }

    public void shutdown() {
        isRunning = false;
        this.interrupt();
    }
}

//  SCHEDULING STRATEGY INTERFACE
interface SchedulingStrategy {
    Elevator selectElevator(List<Elevator> elevators, Request request);
}


// SMART SCHEDULING STRATEGY
class SmartSchedulingStrategy implements SchedulingStrategy {
    @Override
    public Elevator selectElevator(List<Elevator> elevators, Request request) {
        Elevator bestElevator = null;
        int lowestCost = Integer.MAX_VALUE;

        for (Elevator elevator : elevators) {
            int cost = calculateCost(elevator, request);
            
            if (cost < lowestCost) {
                lowestCost = cost;
                bestElevator = elevator;
            }
        }

        return bestElevator;
    }

    private int calculateCost(Elevator elevator, Request request) {
        int distance = Math.abs(elevator.getCurrentFloor() - request.getSourceFloor());
        int queuePenalty = elevator.getRequestCount() * ElevatorConfig.QUEUE_PENALTY_WEIGHT;
        
        // Bonus: If elevator is already moving in the right direction
        int directionBonus = 0;
        if (elevator.getCurrentDirection() == request.getDirection() && 
            elevator.getElevatorState() == ElevatorState.MOVING) {
            directionBonus = -5;
        }
        
        return (distance * ElevatorConfig.DISTANCE_WEIGHT) + queuePenalty + directionBonus;
    }
}

//  ELEVATOR CONTROLLER
class ElevatorController {
    private final List<Elevator> elevators;
    private final SchedulingStrategy schedulingStrategy;
    private final ExecutorService executorService;

    public ElevatorController(int numElevators, SchedulingStrategy strategy) {
        this.elevators = new ArrayList<>();
        this.schedulingStrategy = strategy;
        this.executorService = Executors.newFixedThreadPool(numElevators);
        
        // Initialize elevators
        for (int i = 1; i <= numElevators; i++) {
            Elevator elevator = new Elevator(i);
            elevators.add(elevator);
            executorService.submit(elevator);
        }
    }

    public synchronized void handleRequest(Request request) throws InvalidFloorException {
        validateRequest(request);
        
        System.out.println("\n[CONTROLLER] New " + request);
        
        Elevator selectedElevator = schedulingStrategy.selectElevator(elevators, request);
        
        if (selectedElevator != null) {
            System.out.println("[CONTROLLER] Assigned to Elevator " + selectedElevator.getIdNum() + 
                             " (Current: F" + selectedElevator.getCurrentFloor() + 
                             ", Queue: " + selectedElevator.getRequestCount() + ")");
            selectedElevator.addRequest(request);
        } else {
            System.err.println("[CONTROLLER] ERROR: No available elevator");
        }
    }

    private void validateRequest(Request request) throws InvalidFloorException {
        int source = request.getSourceFloor();
        int dest = request.getDestinationFloor();
        
        if (source < ElevatorConfig.MIN_FLOOR || source > ElevatorConfig.MAX_FLOOR ||
            dest < ElevatorConfig.MIN_FLOOR || dest > ElevatorConfig.MAX_FLOOR) {
            throw new InvalidFloorException(
                String.format("Floor %d or %d is out of bounds [%d-%d]", 
                    source, dest, ElevatorConfig.MIN_FLOOR, ElevatorConfig.MAX_FLOOR));
        }
        
        if (source == dest) {
            throw new InvalidFloorException("Source and destination floors cannot be the same");
        }
    }

    public void printStatistics() {
        System.out.println("\n=== ELEVATOR STATISTICS ===");
        for (Elevator elevator : elevators) {
            ElevatorMetrics m = elevator.getMetrics();
            System.out.printf("Elevator %d: Requests=%d, Floors=%d, AvgWait=%dms%n",
                elevator.getIdNum(), m.getRequestsServed(), m.getFloorsTraversed(), m.getAverageWaitTime());
        }
        System.out.println("===========================\n");
    }

    public void shutdown() {
        System.out.println("\n[CONTROLLER] Shutting down system...");
        elevators.forEach(Elevator::shutdown);
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(5, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
        }
        printStatistics();
    }
}

//  REQUEST GENERATOR
class RequestGenerator implements Runnable {
    private final ElevatorController controller;
    private final Random random;
    private volatile boolean running = true;

    public RequestGenerator(ElevatorController controller) {
        this.controller = controller;
        this.random = new Random();
    }

    @Override
    public void run() {
        while (running) {
            try {
                Thread.sleep(ElevatorConfig.REQUEST_GENERATION_INTERVAL_MS);
                generateRandomRequest();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    private void generateRandomRequest() {
        int source = random.nextInt(ElevatorConfig.MAX_FLOOR + 1);
        int dest = random.nextInt(ElevatorConfig.MAX_FLOOR + 1);

        if (source != dest) {
            try {
                Request request = new Request(source, dest);
                controller.handleRequest(request);
            } catch (InvalidFloorException e) {
                System.err.println("[GENERATOR] ERROR: " + e.getMessage());
            }
        }
    }

    public void stop() {
        running = false;
    }
}

// MAIN SYSTEM CLASS

public class ElevatorSystem {
    public static void main(String[] args) {
        System.out.println("=== ELEVATOR SYSTEM STARTING ===");
        System.out.println("Elevators: " + ElevatorConfig.NUM_ELEVATORS);
        System.out.println("Floors: " + ElevatorConfig.MIN_FLOOR + " to " + ElevatorConfig.MAX_FLOOR);
        System.out.println("(Press Ctrl+C to stop)\n");

        // Initialize controller with smart scheduling
        ElevatorController controller = new ElevatorController(
            ElevatorConfig.NUM_ELEVATORS, 
            new SmartSchedulingStrategy()
        );

        // Start request generator
        RequestGenerator generator = new RequestGenerator(controller);
        Thread generatorThread = new Thread(generator, "RequestGenerator");
        generatorThread.start();

        // Graceful shutdown hook
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\n\n[SYSTEM] Shutdown signal received...");
            generator.stop();
            controller.shutdown();
            System.out.println("[SYSTEM] Shutdown complete");
        }));

        // Keep main thread alive
        try {
            generatorThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}