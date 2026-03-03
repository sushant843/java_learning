class MyThread extends Thread {

    public MyThread(String name) {
        setName(name); // setName()
    }

    @Override
    public void run() {
        System.out.println(getName() + " is running");
        
        try {
            // sleep()
            System.out.println(getName() + " going to sleep for 1 sec...");
            Thread.sleep(1000);

            // currentThread()
            System.out.println("Current running thread: " + Thread.currentThread().getName());
            
            // Checking isInterrupted()
            System.out.println(getName() + " interrupted? " + isInterrupted());

        } catch (InterruptedException e) {
            System.out.println(getName() + " was interrupted during sleep!");
        }
    }
}


class SyncThread extends Thread {
    @Override
    public void run() {
        synchronized (this) {
            System.out.println(getName() + " is waiting...");
            try {
                wait(); // wait()
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println(getName() + " resumed after notify()");
        }
    }
}


public class ThreadMethodsDemo {
    public static void main(String[] args) throws Exception {

        // Creating thread with name
        MyThread t1 = new MyThread("Worker-1");
        MyThread t2 = new MyThread("Worker-2");

        // setPriority()
        t1.setPriority(Thread.MAX_PRIORITY);  
        t2.setPriority(Thread.MIN_PRIORITY);

        // start()
        t1.start();
        t2.start();

        System.out.println("t1 alive? " + t1.isAlive()); // isAlive()

        // join()
        t1.join();
        t2.join();

        System.out.println("Both threads finished.");

        // interrupt()
        MyThread t3 = new MyThread("Interrupt-Thread");
        t3.start();
        t3.interrupt();  // interrupt()

        // yield()
        Thread.yield(); // Hint scheduler to give chance to other threads

        // Demonstrating wait(), notify(), notifyAll()
        SyncThread s1 = new SyncThread();
        SyncThread s2 = new SyncThread();

        s1.setName("Sync-1");
        s2.setName("Sync-2");

        s1.start();
        s2.start();

        Thread.sleep(1000);

        synchronized (s1) {
            s1.notify(); // notify()
        }

        synchronized (s2) {
            s2.notifyAll(); // notifyAll()
        }
    }
}
