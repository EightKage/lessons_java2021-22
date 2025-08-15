package lesson;
import java.util.Scanner;

public class PointToLineDistance {
	

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		double a= 0;
		double b= 0;
		double c= 0;
		double x= 0;
		double y=0;
		double total= 0;
		double total2= 0;
		double total3= 0;
		
		 System.out.println("By: Nnamdi Onyemelukwe ");
	     System.out.println(" Point to line Distance ");
		
		System.out.println("What is the value of a: ");
		
	    a =in.nextDouble();
		System.out.println("What is the value of b: ");
		b =in.nextDouble();
		System.out.println("What is the value of c: ");
		c =in.nextDouble();
		System.out.println("What is the value of x: ");
		x =in.nextDouble();
		System.out.println("What is the value of y: ");
		y =in.nextDouble();
		

		total = Math.abs(a*x+b*y+c);
		total2 = Math.sqrt(Math.pow(a, 2)+Math.pow(b, 2));
		total3 = total/total2;
		System.out.print("the equation of the orignal line: ");
		System.out.println(a +"x +"+b+"y +"+c+"=0");
		System.out.println(" ( "+x+ " , "+y+ " ) " );

	    System.out.println("Distance :" +total3+ "");
		
		   
		
		
//      for the power of the equation use this program 
		

	}

}
