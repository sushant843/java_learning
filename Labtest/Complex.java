public class Complex {
    double real;
    double imag;
    // Constructor to create a complex number
    public Complex(double r, double i) {
        this.real = r;
        this.imag = i;
    }
    // Method to add two complex numbers
    public Complex add(Complex other) {
        double r = this.real + other.real;
        double i = this.imag + other.imag;
        return new Complex(r, i);
    }
    // Method to subtract two complex numbers
    public Complex subtract(Complex other) {
        double r = this.real - other.real;
        double i = this.imag - other.imag;
        return new Complex(r, i);
    }
    // Method to multiply two complex numbers
    public Complex multiply(Complex other) {
        double r = this.real * other.real - this.imag * other.imag;
        double i = this.real * other.imag + this.imag * other.real;
        return new Complex(r, i);
    }
    // Method to display the complex number
    public void display() {
        System.out.println(this.real + " + " + this.imag + "i");
    }
    public static void main(String[] args) {
        Complex c1 = new Complex(5.5, 4);
        Complex c2 = new Complex(1.2, 3.5);
        System.out.print("First Complex Number: ");
        c1.display();
        System.out.print("Second Complex Number: ");
        c2.display();
        
        Complex sum = c1.add(c2);
        System.out.print("Sum: ");
        sum.display();
        Complex diff = c1.subtract(c2);
        System.out.print("Difference: ");
        diff.display();
        Complex prod = c1.multiply(c2);
        System.out.print("Product: ");
        prod.display();
    }}
