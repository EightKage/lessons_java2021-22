package lesson;

import java.util.Scanner;

public class tictactooe {

	public static void main(String[] args) {
		int j = 0;       //First Team 
		int x = 0; 
		Scanner in = new Scanner(System.in);
		int input = 0;
		int flag = 0;
		int CNT = 0; //counter for the number of teams that have been entered
		int i = 0;
		int gameflag = 0;
		
		
		int col = 0;
		int row = 0;
		double n = 0.0;
		String enter = "";
		Findwinner win = new Findwinner();
		int [][] t = new int[4][4];
		
		do {
			cls();
			System.out.println("Football Prediction Program");
			System.out.println("by Nnamdi Onyemelukwe");
			System.out.println(" ");
			System.out.println("Enter one of the following commands");
			System.out.println("1 -> Add Teams");
			System.out.println("2 -> Edit Teams");
		}while(input != 2);
			
		

	}

	private static void cls() {
		// TODO Auto-generated method stub
		
	}

}
