package lesson;

import java.util.Scanner;

public class MonteCarloMethod {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);

		double x = 0;
		double y = 0;
		int i = 0;
		double a = 0;
		double p1 = 0;
		int circle = 0;
		
		
		while(a >= 0) {
			System.out.println(" Monte carlo Program ");
			System.out.println(" By Nnamdi Onyemelukwe");
			System.out.println(" that will ask for the number of iterations to approximate pi."); 
			System.out.println(" Enter a negative number to end the program.");
			System.out.print(" How many time this to do you want this program to run: ");
			a = scnr.nextInt();
			
			circle = 0;
			for(i = 1; i<= a;i = i+1) {
				x = 2 * Math.random();
				y = 2 * Math.random();
				
				if(Math.pow(x-1, 2) + Math.pow(y-1, 2) <= 1) {
					circle = circle +1;
					
					
				} //if

				
				
			} //for
			p1 = 4 * circle/a;
			if (a >= 0) {
				System.out.println(" This is Pi: "+p1);
				System.out.println();
				System.out.println("Press enter to continue.");
				scnr.nextLine();
				scnr.nextLine();
			} //if
			
			for (i = 1; i <= 1000; i++) {
				System.out.println();
			} //for
			
		} //while
		System.out.println("DONE");
		
	} //main

} //class