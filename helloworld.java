package lesson;
import java.util.Scanner;

public class helloworld {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int first = 7;
		int second = 8;
		int total = 0;
	//  -----------------
		System.out.print("Please enter the first number:");
		first = in.nextInt();
		System.out.print("Please enter the second number:");
		second = in.nextInt();
	//   Scanner program 
		total = first + second;
		System.out.println("Hello World");
		System.out.println("Nnamdi Onyemelukwe");
		System.out.println("did you know that 7+8 " +total);
		System.out.print("did you know that "+first+" + "+second+" = " +total);
	//  this makes it usable for the user, a diffrent way of writing the equation on top
	//  addition
		total = first - second;
		System.out.println("7-8 =" +total);
	//  subtraction
		total = first * second;
		System.out.println("7 * 8 =" +total);
	//   Multiple
		total = first / second;
		System.out.println("7/8 =" +total);
	//  divide
		total = first % second;
		System.out.println("7%8 =" +total);
	//  remainder divison 
		double sr = 8;
		sr = Math.sqrt(total);
//      Square root for the code
		System.out.println("sq root of" +total+" is " +sr);
		total = first - second;
		System.out.print("did you know that "+first+" - "+second+" = " +total);
	//  only switch the actual symbols you are using as youre operator such as +,-,*, etc 

		double price = 1.23456;
		System.out.printf("%.2f",price);
//      this command will print the number with 2 decimal places
		
		System.out.printf("%10.2f", price);
//      This will print the number with 2 decimal places but will be 10 characters in length. 
//      This command also gives a field width 
		
		double price1 = 1.234546;
		System.out.printf("%.2f", price1);
		System.out.println();
		
		
		
		
		
		
		
		
		
	}
	
	
	
	

}
