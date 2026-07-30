import java.util.Scanner;
class Complex {
    double real;
    double imag;
    static int objectCount = 0;

    Complex() {
        this.real = 0.0;
        this.imag = 0.0;
        objectCount++;
    }
    Complex(double real, double imag) {
        this.real = real;
        this.imag = imag;
        objectCount++;
    }

    static int getObjectCount() {
        return objectCount;
    }

    Complex doAddition(Complex c) {
        Complex result = new Complex();
        result.real = this.real + c.real;
        result.imag = this.imag + c.imag;
        return result;
    }

    Complex doAddition(int value) {
        Complex result = new Complex();
        result.real = this.real + value;
        result.imag = this.imag;
        return result;
    }

    Complex doAddition(double value) {
        Complex result = new Complex();
        result.real = this.real;
        result.imag = this.imag + value;
        return result;
    }

    void display() {
        if (imag >= 0)
            System.out.println(real + " + " + imag + "i");
        else
            System.out.println(real + " - " + Math.abs(imag) + "i");
    }
}

public class ComplexDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter real and imaginary part of first Complex number: ");
        double r1 = sc.nextDouble();
        double i1 = sc.nextDouble();
        Complex c1 = new Complex(r1, i1);

        System.out.print("Enter real and imaginary part of second Complex number: ");
        double r2 = sc.nextDouble();
        double i2 = sc.nextDouble();
        Complex c2 = new Complex(r2, i2);

        System.out.print("c1 = ");
        c1.display();
        System.out.print("c2 = ");
        c2.display();
        Complex c3 = c1.doAddition(c2);
        System.out.print("c3 = c1 + c2 = ");
        c3.display();

        System.out.print("Enter an integer to add to the real part of c3: ");
        int intVal = sc.nextInt();
        Complex c4 = c3.doAddition(intVal);
        System.out.print("After adding int " + intVal + " -> ");
        c4.display();

        System.out.print("Enter a double value to add to the imaginary part: ");
        double doubleVal = sc.nextDouble();
        Complex c5 = c4.doAddition(doubleVal);
        System.out.print("After adding double " + doubleVal + " -> ");
        c5.display();
        System.out.println("Total Complex objects created: " + Complex.getObjectCount());

        sc.close();
    }
}