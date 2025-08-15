package lesson;
import java.util.Scanner;

public class Flags_sentinel_Vals {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		double sum = 0.0;
		double avg = 0.0;
		double input = 0.0;
		int count = 0;
		
		while(input >= 0) {
			System.out.print("Please enter a value , enter a negative ");
			input = scnr.nextDouble();
			if(input >= 0) {
				count = count +1;
				sum = sum+input;
				
			}
		}
		scnr.close();
		if(count > 0) {
			avg = sum/count;
			System.out.printf("%20s %20s %20s\n","# of items entered","Sum of items","Average of items");
			System.out.printf("%20d %20.2f %20.2f\n",count,sum,avg);
			
			
		}
		else {
			System.out.println("No Data Entered");
		}
		

	}

}
