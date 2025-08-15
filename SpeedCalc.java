package lesson;
import java.util.Scanner;

public class SpeedCalc {

	public static void main(String[] args) {
	//  want the user to understand what he is trying to calculate 
		
		int total = 0;
		int secs  = 0;
		Scanner in = new Scanner(System.in);
		System.out.println("Speed Calculator");
		System.out.println("Nnamdi Onyemelukwe");
		System.out.print("How many seconds it takes you to travel 1 mile? ");
		secs = in.nextInt();
		total = 3600/secs;
		System.out.print("Your speed would be " +total+ " MPH");
		
		//ask Pleaes enter the number of seconds as in integer that is taking you to drive one mile:
		
	}

}
