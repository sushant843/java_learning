

import java.util.Scanner; 
public class Quadratic { 
    public static void main(String[] args) { 
        int a = 1; 
        int b = 1; 
        int c = -6; 
        if ((b*b-4*a*c) > 0) { 
            System.out.println("There are two different Roots: "); 
            double root1 = (-b + Math.sqrt(b*b-4*a*c))/(2*a); 
            double root2 = (-b - Math.sqrt(b*b-4*a*c))/(2*a); 
            System.out.println("root1 = " + root1); 
            System.out.println("root2 = " + root2); 
        } 
        if ((b*b-4*a*c) < 0) { 
            System.out.println("Imaginary Roots"); 
        } 
        if ((b*b-4*a*c) == 0) { 
            double root = (-b)/(2*a); 
            System.out.println("The Roots are Equal and = " + root); 
        } 
    } 
} 
