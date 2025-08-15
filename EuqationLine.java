package lesson;
import java.util.Scanner;


public class EuqationLine {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		double x =0;
		double x1 =0;
		double y1 =0;
		double y =0;
		double m =0;
		double b =0;
		
		
		System.out.println("By: Nnamdi Onyemelukwe ");
	    System.out.println(" Linear Equation ");
		System.out.println(" write down your x value: ");
		x = scnr.nextDouble();
		System.out.println(" write down your y value: ");
		y = scnr.nextDouble();
		System.out.println(" write down your x1 value: ");
		x1 = scnr.nextDouble();
		System.out.println(" write down your y1 value: ");
		y1 = scnr.nextDouble();
		m = (y-y1)/(x-x1);
		b = y1-m*x1;
		System.out.println(" You entered the following information: ");
		System.out.println(" The point (x,y): ("+x+","+y+")");
		System.out.println(" The point (x1,y1): ("+x1+","+y1+")");
		System.out.println(" The slope of the line m = " +m);
		System.out.println(" The y-intercept is b = " +b);
		System.out.println("y = "+ m + "x + " + b);

		

		

	}

}
