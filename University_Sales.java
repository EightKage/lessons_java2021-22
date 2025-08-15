package lesson;
import java.util.Scanner;

public class University_Sales {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		
		double original_price = 0;
		double discounted_price = 0;
		double sales_tax = 0;
		double total_price = 0;
		double total_savings = 0;
		
		System.out.println("By: Nnamdi Onyemelukwe ");
	    System.out.println(" Sales Receipt: University Bookstore ");
		
		System.out.print(" Enter the cost of your item: ");
	    original_price = scnr.nextDouble();
	    System.out.println();
	    
	    if(original_price >= 128) {
	    	discounted_price = original_price * .16;
	    	sales_tax = discounted_price * .06;
	    	total_price = discounted_price + sales_tax;
	    	total_savings = original_price - discounted_price;
	    	
	    	
	    }
	    else {
	    	discounted_price = original_price * .08;
	    	sales_tax = discounted_price * .06;
	    	total_price = discounted_price + sales_tax;
	    	total_savings = original_price - discounted_price;
	    	
	    }
	    System.out.printf(" Original Price:  $" + "%.2f\n", original_price);
	    System.out.printf(" Discounted Price:  $" + "%.2f\n", discounted_price);
	    System.out.printf(" Sales Tax:  $" + "%.2f\n", sales_tax);
	    System.out.printf(" Total Price  $" + "%.2f\n", total_price);
	    System.out.printf(" The amount of savings: $"+"%.2f", total_savings);
		
	    scnr.close();
	}

}
