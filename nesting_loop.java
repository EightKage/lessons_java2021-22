package lesson;

import java.util.Scanner;

public class nesting_loop {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		int rows = 0;
		int x = 0;
		int y = 0;
		
		
		System.out.print("this will print a triangle for you. How many rows would you like?: ");
		rows = scnr.nextInt();
		
		for(x = 1; x<=rows; x=x+1)
		{
			for(y=1; y<=x; y=y+1)
			{
				System.out.print("*");
			}
			
			System.out.println();
		}
		
		scnr.close();
	}
}

	

