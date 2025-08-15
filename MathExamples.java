package lesson;
import java.util.Scanner;

public class MathExamples {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		double m =0;
		double x1 =0;
		double y1 =0;
		double b =0;
		System.out.println("Enter the Slope Value of the line : ");
		m = scnr.nextDouble();
		System.out.println("Enetr the X value of the line : ");
		x1 = scnr.nextDouble();
		System.out.println("Enetr the Y value of the line : ");
		y1 = scnr.nextDouble();
		m = -1/m;
		b = y1-m*x1;
		System.out.println("The equation of the line perpendicular is: ");
		System.out.println("y = "+ m + "x + " + b);
//  	How to do math on java 
//		with this you can do pretty much any equations tfhat you can program

		

		
		

	}

}
