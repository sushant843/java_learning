public class MotionEquations {
    public static void main(String[] args) {
       
        double u = 10.0; 
        double a = 2.0;  
        double t = 5.0;  

        
        double s = (u * t) + (0.5 * a * t * t);

        
        double v = u + (a * t);

        
        System.out.println("Initial velocity (u): " + u + " m/s");
        System.out.println("Acceleration (a): " + a + " m/s²");
        System.out.println("Time (t): " + t + " s");
        System.out.println("Displacement (s): " + s + " m");
        System.out.println("Final velocity (v): " + v + " m/s");
    }
}

