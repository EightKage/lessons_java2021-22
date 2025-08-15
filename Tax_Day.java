package lesson;
import java.util.Scanner;


public class Tax_Day {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		
		double taxable_income = 0;
		double income = 0;
		double tax = 0;
		double total = 0;
		double Overall_Tax = 0;
		double Overall_Tax_Rate = 0;
		
		
		System.out.println(" Tax Calculator ");
        System.out.println("By: Nnamdi Onyemelukwe ");
        
		System.out.println(" This program will display how much tax you will need to pay based on your tax income: ");
		System.out.println();
		System.out.println();
		System.out.println(" Please  enter your taxable amount of income for the year? ");
		taxable_income = scnr.nextDouble();
		income = taxable_income;
		if (taxable_income <= 9525) {
			tax = income * .1;
			total=total + tax;
			income = 0;
			
			
			
		}
		else {
			tax = 9525 *.1;
			total=total+tax;
			income = income - 9525;
			
		}
		System.out.printf(" The amount of tax due for the 0 - 9525 bracket is $ " + "%.2f\n", tax);
		
		if (taxable_income <= 29175) {
			tax = income * .12;
			total=total + tax;
			income = 0;
			
		}
		else {
			tax = 29175 *.12;
			total=total+tax;
			income = income - 29175;
			
		}
		System.out.printf(" The amount of tax due for the 9526 - 38700 bracket is $ " + "%.2f\n", tax);

		
		if (taxable_income <= 43800) {
			tax = income * .22;
			total=total + tax;
			income = 0;	
			
			
		}
		else {
			tax = 43800 *.22;
			total=total+tax;
			income = income - 43800;

			
		}
		
		System.out.printf(" The amount of tax due for the 38701 - 82500 bracket is $ " + "%.2f\n", tax);

		if (taxable_income <= 75000) {
			tax = income * .24;
			total=total + tax;
			income = 0;
			
			
			
		}
		else {
			tax = 75000 *.24;
			total=total+tax;
			income = income - 75000;
			
		}
		System.out.printf(" The amount of tax due for the 82501 - 157500 bracket is $ " + "%.2f\n", tax);

		
		
		if (taxable_income <= 42500) {
			tax = income * .32;
			total=total + tax;
			income = 0;
			
			
			
		}
		else {
			tax = 42500 *.32;
			total=total+tax;
			income = income - 42500;
			
		}
		System.out.printf(" The amount of tax due for the 157501 - 200000 bracket is $ " + "%.2f\n", tax);

		
		
		if (taxable_income <= 30000) {
			tax = income * .35;
			total=total + tax;
			income = 0;
			
			
			
		}
		else {
			tax = 300000 *.35;
			total=total+tax;
			income = income - 300000;
			
		}
		System.out.printf(" The amount of tax due for the 200001 - 500000 bracket is $ " + "%.2f\n", tax);

		
		
		if (taxable_income <= 500000) {
			tax = income * .37;
			total=total + tax;
			income = 0;
			
			
			
		}
		else {
			tax = 500000 *.37;
			total=total+tax;
			income = income - 500000;
			
		}
		
		System.out.printf(" The amount of tax due for the 500000 - and up bracket is $ " + "%.2f\n", tax);
		
		
		

		Overall_Tax = total / taxable_income * 100;
		System.out.printf(" Overall Tax Rate:" + "%.2f\n", Overall_Tax);
		
		
		
		Overall_Tax = total / taxable_income * 100;
		System.out.printf(" Overall Tax Rate:" + "%.4f\n", Overall_Tax);
		



		
		

		
		
		
		
	}
	
	
	
}

