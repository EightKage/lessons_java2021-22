package lesson;
import java.util.Scanner;


public class tes {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);

		int num = 0;
		double total = 1;
		int i = 1;
		double total2 = 1;
		
		
		System.out.println("By: Nnamdi Onyemelukwe ");
	    System.out.println(" Factorials ");
		System.out.println("This will ask for a number to find the factorial of. The program will then calculate the factorial and display the answer.  ");
		
		System.out.println(" Enter the number to find the factorial for:" );
	    num = scnr.nextInt();
	    System.out.println();
	    System.out.printf("%10s", "For Loop");
		System.out.printf("%20s\n", "while Loop");
		
		
		
		for(i = num; i >= 1; i=i-1) 
		{
			total = total * i;
		}
		System.out.printf("%10.0f", total);

		i=1;
		while(i <= num)
		{
			total2 = total2 * i;
			i = i +1;
			
			
			
		}
		System.out.printf("%20.0f", total2);

		
		
		scnr.close();
	}

}
