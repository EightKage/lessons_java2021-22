package lesson;

import java.util.Scanner;

public class whileLoop {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		System.out.print("Please print your name ");
		String name = scnr.nextLine();
		System.out.print("How many time would you like it printed: ");
		int num = scnr.nextInt();
		int count = 0;
		while(count<num)
		{
			count = count +1;
			System.out.println(count + ".)" +name);
			
		}
		System.out.println("done");
		// while loop 
		
		do {
			System.out.println("done");
			
			
			

		}while(num >= 0);
		// checks after, asks it to do the code you give it, then checks with a while loop after
		
		

		
	}

}
