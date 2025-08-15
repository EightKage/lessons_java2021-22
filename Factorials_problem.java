package lesson;
import java.util.Scanner;



public class Factorials_problem {

	public static void main(String[] args) {

		int Number, i;
		
		System.out.println("Please Enter any number to Find Factors: ");
		Number = scnr.nextInt();
		
		for(i = 1; i <= Number; i++) {
			if(Number%i == 0) {
				System.out.println(i + " and " + Number/i);

			}
		}


	}

}
