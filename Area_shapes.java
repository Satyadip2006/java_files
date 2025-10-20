package polymorphism;

import java.util.Scanner;

class shape{
	public float area(float a,float b) {
		return (a*b);
	}
	
	public float area(float r) {
		return (float)(r*r*3.14);
	}
	
	public float area(float a,float b,float c) {
		float s=(float)((a+b+c)/2.0);
		float area=(float)(Math.sqrt(s*(s-a)*(s-b)*(s-c)));
		return area;
	}
	
}
public class Area_shapes {
	public static void main(String[] args) {
		shape sh=new shape();
		Scanner scanner= new Scanner(System.in);
		int choice;
	
		System.out.println("Enter 1 for rectangle");
		System.out.println("Enter 2 for Circle");
		System.out.println("Enter 3 for Triangle");
		System.out.println("Enter 0 to exit");
		System.out.println("Enter your choice");
		choice=scanner.nextInt();
		if (choice==1) {
			float a,b;
			System.out.println("Enter two sides of rectangle");
			a=scanner.nextFloat();
			b=scanner.nextFloat();
			System.out.println("Area of Rectangle="+sh.area(a,b));
			
		}
		else if (choice==2) {
			float a;
			System.out.println("Enter radius of Circle");
			a=scanner.nextFloat();
			System.out.println("Area of Circle="+sh.area(a));
			
		}
		else if (choice==3) {
			float a,b,c;
			System.out.println("Enter three sides of Triangle");
			a=scanner.nextFloat();
			b=scanner.nextFloat();
			c=scanner.nextFloat();
			System.out.println("Area of Triangle="+sh.area(a,b,c));
			
		}
		else if (choice==0) {
			System.out.println("Program closing");
			return;
			
		}
		else {
			System.out.println("Wrong choice Try again");
		}
		Area_shapes.main(args);
		
	}
}
