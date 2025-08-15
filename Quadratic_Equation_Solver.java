package lesson;
import java.util.Scanner;


public class Quadratic_Equation_Solver {
	

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		
		double a = 0;
		double b = 0;
		double c = 0;
		double x1 = 0;
		double x2 = 0;
		
		
		System.out.println("By: Nnamdi Onyemelukwe ");
	    System.out.println(" Quadratic Equation Solver ");
	    
	    System.out.print(" Enter number for the letter A: ");
	    a = scnr.nextDouble();
	    System.out.println();
	    System.out.print(" Enter number for the letter B: ");
	    b = scnr.nextDouble();
	    System.out.println();
	    System.out.print(" Enter number for the letter C: ");
	    c = scnr.nextDouble();
	    System.out.println();
	    	    
	    
	    if(b*b-4*a*c > 0) {
		    x1 = (-b+Math.sqrt(b*b-4*a*c))/(2*a);
		    x2 = (-b-Math.sqrt(b*b-4*a*c))/(2*a);
		    System.out.println("there are 2 real solution:");	
		    System.out.print(" X =  ");
		    System.out.printf( "%.4f\n", x1);
		    System.out.println("OR");
		    System.out.print(" X = ");
		    System.out.printf( "%.4f\n", x2);
		    
		    
	    }
	    if(b*b-4*a*c == 0) {
		    x1 = (-b+Math.sqrt(b*b-4*a*c))/(2*a);
		    System.out.println("there are 1 real solution:");	
		    System.out.print(" X =  ");
		    System.out.printf( "%.4f\n", x1);
		    
		    
	    }
	    if(b*b-4*a*c < 0) {
		    System.out.println("there are no real solution:");	
		 
		    
		    
	    }
	    scnr.close();
	    
	    

	}

}
