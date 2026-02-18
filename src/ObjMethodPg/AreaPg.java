package ObjMethodPg;

import java.util.Scanner;

public class AreaPg {
	
	Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		
		 AreaPg ob = new AreaPg();

	        // Method without return type and without parameters
	        ob.areaOfCircle1();

	        // Method without return type and with parameters
	        ob.areaOfTriangle(10, 5);

	        // Method with return type and without parameters
	        double sq = ob.areaOfSquare();
	        System.out.println("Area of Square = " + sq);

	        // Method with return type and with parameters
	        double cir = ob.areaOfCircle2(7);
	        System.out.println("Area of Circle = " + cir);
		
    }
	// 1. Method without return type and without parameters
    public void areaOfCircle1() {
        System.out.print("Enter radius of circle: ");
        double r = sc.nextDouble();
        double area = 3.14 * r * r;
        System.out.println("Area of Circle = " + area);
    }

    // 2. Method without return type and with parameters
    public void areaOfTriangle(double base, double height) {
        double area = 0.5 * base * height;
        System.out.println("Area of Triangle = " + area);
    }

    // 3. Method with return type and without parameters
    public double areaOfSquare() {
        System.out.print("Enter side of square: ");
        double side = sc.nextDouble();
        double area = side * side;
        return area;
    }
 // 4. Method with return type and with parameters
    public double areaOfCircle2(double r) {
        double area = 3.14 * r * r;
        return area;
    }

}
