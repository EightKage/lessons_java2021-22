package lesson;
import java.util.Scanner;

public class Investment_program {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		
		double balance;
		double rate = 0;
		double interest = 0;
		double target = 0;
		int year = 0;
		System.out.println("Interest program");
		System.out.println("By Nnamdi Onyemelukwe");
		System.out.println("This program will format an investment table until you find the target amount.");
		
		System.out.print("Investment amount: ");
		balance = scnr.nextDouble();
		
		System.out.print("Interest rate per year: ");
		rate = scnr.nextDouble();
		
		System.out.print("Target amount: ");
		target = scnr.nextDouble();
		
		System.out.printf("%10s", "Year");
		System.out.printf("%15s", "Interest");
		System.out.printf("%20s\n", "Balance");
		System.out.println();
		
		System.out.printf("%10d", year);
		System.out.printf("%15.2f", interest);
		System.out.printf("%20.2f\n", balance);
		
		while(balance < target) {
			year = year+1;
			interest = balance*rate;
			balance = balance + interest;
			System.out.printf("%10d", year);
			System.out.printf("%15.2f", interest);
			System.out.printf("%20.2f\n", balance);
			
		}
	

	scnr.close();
	}
	

}
