public class MotionEquations {
    public static void main(String[] args) {
        double u = 10.0;
        double a = 2.0; 
        double t = 5.0;
        double s = u * t + 0.5 * a * t * t;
        double v = u + a * t;
       System.out.println("Displacement (s) = " + s);
        System.out.println("Final Velocity (v) = " + v);
    }
}
