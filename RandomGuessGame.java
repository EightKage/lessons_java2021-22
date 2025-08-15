package lesson;

import java.util.Scanner;

public class RandomGuessGame {

	public static void main(String[] args) {
		int input = 0;
		String enter = "";
		int i = 0;
		int L = 0;
		int H = 0;
		int C = 0;
		int G = 0;
		int X = 0;
		int flag = 0;
		Scanner in = new Scanner(System.in);
		do {
			
			
			for(i=0;i<50;i++) {
				System.out.println("");

			}
			
			System.out.println("Random Number Game");
			System.out.println("By: Nnamdi Onyemelukwe");
			System.out.println("Enter one of the following commands:");
			System.out.println("1 - This Program Will Guess Your Number ");
			System.out.println("2 -  Guess My Number ");
			System.out.println("3 - exit");
			System.out.println("Enetr Your Option ");
			input = in.nextInt();
			enter = in.nextLine();
			in.nextLine();
			
			switch(input) 
			{
			case 1:
				cls();
				L = 1;
				H = 1000;
				flag = 0;
				C = 0;
				do {
				cls();
				G = (H + 1)/2;
				System.out.println("I believe ypur number is:" +G);
				System.out.println("Am i to high or low or correct?");
				C = C+1;
				enter = in.nextLine();
				if(enter.equals("H") || enter.equals("H")) {
					H = G;
					
				}
				if(enter.contentEquals("L") || enter.contentEquals("L")) {
					L = G;
					
				}
				if(enter.contentEquals("C") || enter.contentEquals("C")) {
					System.out.println("I gueesed your number in" +C+ "tries");
					System.out.println("Press Enetr to the menu");
					System.out.println();
					enter = in.nextLine();
					flag = 1;
				}
				if(C > 12) {
					System.out.println("You must have made a mistake siR");
					System.out.println("Press Enetr to continue");
					enter = in.nextLine();
					break;
				}


			}while(flag != 1);
				
			
			case 2:
				cls();
				H = 1000;
				L = 1;
				flag = 0;
				C = 0;
				X = (int)(Math.random()*1000 +1);
				do {
					System.out.println("The number is between" +L+ " and " +H);
					System.out.print("What is your guess? ");
					G = in.nextInt();
					in.nextLine();
					C = C+1;
					if(G<X) {
						H = G;
						System.out.print("Too High!!");

					}
					if(G>X) {
						L = G;
						System.out.print("Too low!!");

					}
					if(G==X) {
						System.out.println("Good Job!!!!");
						flag = 1;
						System.out.println("You gueesed My number in" +C+ "tries");
						
					if(C <= 6) {
						System.out.println();
						System.out.println("Wow your a mind Reader huh!!!");
					}
					if(C>6 & C<=10) {
						System.out.println();
						System.out.println("Decent i guess");
					}
					if(C>10) {
						System.out.println();
						System.out.println("You need help dawg ");
					}
					System.out.println("Press Enetr to continue");
					enter = in.nextLine();
					break;
					}
				}while(flag != 1);
				
			
			case 3:
				cls();
				System.out.println("Thanks for playing with me friend! ahooo ");
				enter = in.nextLine();

				
			default:
				System.out.println("Done.");
				break;

		}

	}while(input != 0);
	
	}
	private static void cls() {
		for(int i = 1; i <= 50; i=i+1)
		{
			System.out.println();
		}
		

	}

}
