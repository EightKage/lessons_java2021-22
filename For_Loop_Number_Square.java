package lesson;
import java.util.Scanner;


public class For_Loop_Number_Square {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		
		
		int cube;
		double sqrt = 0; 
		int a = 0;
		int b = 0;	
		int c = 0;
		
		
		System.out.println("By: Nnamdi Onyemelukwe ");
	    System.out.println(" For Loop Number Square ");
	    
	    System.out.print(" Pleaes enter in the Starting number: ");
	    a = scnr.nextInt();
	    System.out.print(" Please enter in the ending numbe: ");
	    b = scnr.nextInt();
	 
	    System.out.println();
	    
	    System.out.printf("%10s", "Number");
	    System.out.printf("%15s", "Square");
	    System.out.printf("%20s", "Cubed");
	    System.out.printf("%25s", "Square Root");
	    System.out.println("");

 
	    for(c = a; c <= b; c = c + 1) {
		    System.out.printf("%10s", c);
		    System.out.printf("%15s", c*c);
		    System.out.printf("%20s", c*c*c);
		    sqrt = Math.sqrt(c);
		    System.out.printf("%25.4f", sqrt);
		    

	    }
	    System.out.println();
	    System.out.println("Finished");
	    scnr.close();


	    

		

	}

}
