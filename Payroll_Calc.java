package lesson;
import java.util.Scanner;

public class Payroll_Calc {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		
		double hours =0;
		double wage = 0;
		double normal_wage = 0;
		double overtime_wage = 0;
		double gross_pay = 0;
		double net_pay = 0;
		double deductable = 0;
		
		
		System.out.println("By: Nnamdi Onyemelukwe ");
	    System.out.println(" PayRoll Calculator ");
	    System.out.println();
	    System.out.print(" Enter the number of hours worked: ");
	    hours = scnr.nextDouble();
	    System.out.print(" Enter your hourly wage: ");
	    wage = scnr.nextDouble();
	    System.out.println();
	    
	    if(hours > 40) {
	    	normal_wage = wage * 40;
	    	overtime_wage = (hours - 40) * (wage * 1.5);
	    	gross_pay = normal_wage + overtime_wage;
	    	net_pay = gross_pay * .75;
	    	deductable = gross_pay * .25;
	    }
	    else{
	    	normal_wage = wage * hours;
	    	overtime_wage =0;
	    	gross_pay = normal_wage;
	    	net_pay = gross_pay * .75;
	    	deductable = gross_pay * .25;
	    	
	    	
	    }
	    
	    System.out.println();
	    System.out.printf(" Normal pay  $" + "%.2f\n", normal_wage);
	    System.out.printf(" Overtime pay  $" + "%.2f\n", overtime_wage);
	    System.out.printf(" Your Gross pay  $" + "%.2f\n", gross_pay);
	    System.out.printf(" N pay  $" + "%.2f\n", normal_wage);
	    System.out.printf(" The amount of deduction: $"+"%.2f", deductable);
	    


	    
	    
	    
	    
	    
	    
	    
	    
		
		


	}

}
