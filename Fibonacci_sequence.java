package lesson;
import java.util.Scanner;


public class Fibonacci_sequence {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		int num = 0;
		int i = 0;
		int s = 0;
	
		int num1 = 0;
		int num_find = 0;
		
		
		System.out.println("By: Nnamdi Onyemelukwe ");
	    System.out.println(" Factorials ");
	    
	    System.out.println(" Enter the number to find the factorial for:" );
	    num = scnr.nextInt();
	    System.out.println();
	    System.out.println(" Enter the number to find the factorial for:" );
	    num1 = scnr.nextInt();
	    System.out.println();
	    System.out.println(" Enter the number to find the factorial for:" );
	    s = scnr.nextInt();
	    System.out.println();
	    
	    
	    if(num<=num1) {
	    	System.out.print(num+","+num1);
	    	for(i = 1; i<=s; i++) {
	    		num_find = num + num1;
	    		System.out.print(","+num_find);
	    		num = num1;
	    		num1 = num_find;
	    		
	    	}
	    	
	    }
	    else {
	    	System.out.print(num1+" ,"+num);
	    	for(i = 1; i <= s; i++) {
	    		num_find = num1 + num;
	    		System.out.print(" ,"+num_find);
	    		num1 = num;
	    		num = num_find;
	    	}
	    }
	    scnr.close();
		
	    
	    

	}

}
