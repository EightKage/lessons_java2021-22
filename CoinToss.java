package lesson;
import java.util.Scanner;

public class CoinToss {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		double n = 0.0;
		int toss = 0;
		int i = 0;
		int heads = 0;
		int tails = 0;
		int edge = 0;
		System.out.println(" Coin Toss Program ");
		System.out.println("By Nnamdi Onyemelukwe");
		System.out.println("The program will ask for the number of tosses you would like and then “toss” the coin that number of times and give you a report of the results.");
		System.out.println("The program will end when you enter a negative value for the number of tosses.");

		System.out.println();
		do {
			System.out.println();
			System.out.print("PLEASE ENTER THE NUMBER OF TOESES, ENTER A NEGATIVE VALUE TO END PROGRAM: ");
			toss = scnr.nextInt();
			heads = 0;
			tails = 0;
			edge = 0;
			for(i = 1; i <= toss; i = i + 1) {
				n = Math.random();
				if(n < .5) {
					tails = tails +1;
					
				}
				if(n > .5) {
					heads = heads +1;
					
				}
				if(n == .5) {
					edge = edge +1;
					
				}
				
			}
			if(toss >= 0) {
				System.out.println();
				System.out.println("Number of tosses: "+toss);
				System.out.println("Toesses on heads: "+heads);
				System.out.println("Toesses on tails: "+tails);
				System.out.println("Toesses on edge: "+edge);


			}

			
		}
		while(toss >= 0);
		System.out.println();
		System.out.println("Thank you for using the coin toss program! ");
		scnr.close();




	}

}
