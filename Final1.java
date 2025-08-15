package lesson;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.Scanner;

public class Final1 {

		private static final String[] d = null;

		public static void main(String[] args) throws FileNotFoundException {
			Scanner in = new Scanner(System.in);
			int input = 0;
			int flag = 0;
			int CNT = 0; //counter for the number of teams that have been entered
			int I = 0;
			int TW = 0; //total wins
			int TL = 0; //total games
			int j = 0;       //First Team 
			int x = 0;       //Second Team
			double cow1 = 0;
			double cow2 = 0;
			int W = 0;
			int L = 0;
			int y = 0;
			int flagp = 0;
			int [] p =new int [5];
			boolean loop = true;
			String enter = "";
			
			String [] [] T = new String [100][4];
			String [] d = new String [6];


			do
			{
				cls();
				System.out.println("Football Prediction Program");
				System.out.println("by Nnamdi Onyemelukwe");
				System.out.println(" ");
				System.out.println("Enter one of the following commands");
				System.out.println("1 -> Add Teams");
				System.out.println("2 -> Edit Teams");
				System.out.println("3 -> Delete Teams");
				System.out.println("4 -> Display Team Stats");
				System.out.println("5 -> Prediction Option");
				System.out.println("6 -> Save Data");
				System.out.println("7 -> Load Data");
				System.out.println("8 -> Quit");
				System.out.println(" ");
				
				System.out.print("Enter your option: ");
				d[0] = in.nextLine();
				try {									// for making sure users dont break programs
					input = Integer.parseInt(d[0]);
					
				}
				catch(Exception err)
				{
					input = 9;
				}
				
				System.out.println(" ");
				switch (input)
				{
				
					case 1:
						flag = 0; 				// flag reset
						do
						{
							cls();
							System.out.println("Add Teams");
							System.out.println(" By: Nnamdi Onyemelukwe");
							System.out.println();
							System.out.println("Enter The Team Name , or click / for menu"); 
							enter = in.nextLine();
							if(enter.equals("/"))
								{
								flag = 1; 
								break;

								}
							d[0] = enter;
							System.out.println();
							System.out.println("Enter the number of wins for "+ d[0]+", or / for the Main Menu: ");
						enter = in.nextLine();
						if (enter.equals("/")) {
							flag = 1;
							break;
						}
						try {
							p[0] = Integer.parseInt(enter);
						}
						catch(Exception err) {
							enter = "0";
						}
						d[1] = enter;
						System.out.println();
						System.out.println("Enter there number of loses, or / for the Main Menu: ");
						enter = in.nextLine();
						if (enter.equals("/")) {
							flag = 1;
							break;
						}
						try {
							p[0] = Integer.parseInt(enter);
						}
						catch(Exception err) {
							enter = "0";
						}
						d[2] = enter;
						CNT = CNT + 1;						// putting variables into the array
						T[CNT][1] = d[0];
						T[CNT][2] = d[1];
						T[CNT][3] = d[2];
						}while(flag != 1);             // end do loop for CASE 1
						break;
						
								
					case 2:
						do
						{
							cls();
							System.out.println("Edit Teams");
							System.out.println("By Nnamdi Onyemelukwe ");
							System.out.println();
							if(CNT == 0 )
							{
								System.out.println("Sorry there are no team loaded, Press enter to contiune");
								enter = in.nextLine();
								break;
								
							}
							for(I = 1; I<=CNT; I=I+1) {
								System.out.println(I + ")" + T[I][1]);
							}
							System.out.print("Enter the number of item to edit  ");
							System.out.println("Press enter to continue, / for menu"); 
							enter = in.nextLine();
							if( enter.equals("/"))
								{
								flag = 1;
								break;
								}
							System.out.println();
							System.out.println();
							try {
								j=Integer.parseInt(enter);
								

							}
							catch(Exception err) {
								System.out.println("You have entered a Invalid response");
								j = 0;
							}
							if(j>=1 && j<=CNT) {
								System.out.println("Press 'enter' to accept the value or enter the corrected value");

								System.out.println(T[I][1]);
								enter = in.nextLine();
								if (enter.equals(""))
								{
								T[I][1] = T[I][1];
								}
								else
								{
								T[I][1] = enter;
								}
								System.out.println(T[I][2]);
								enter = in.nextLine();
								if (enter.equals(""))
								{
								T[I][2] = T[I][2];
								}
								else
								{
								T[I][2] = enter;
								}
								System.out.println(T[I][3]);
								enter = in.nextLine();
								if (enter.equals(""))
								{
								T[I][3] = T[I][3];
								}
								else
								{
								T[I][3] = enter;
								}
								
								
							}
							else {
								System.out.println(" ");
								System.out.println(" Invalid Number ");
								System.out.println("  ");
								
								System.out.println("Press enter to continue"); 
								enter = in.nextLine();
							}						
							
						} while (flag != 2);
					break;					
						
					case 3:
						flag = 0;
						while (flag == 0) 
						{	
							cls();
							System.out.println("Delete Teams");
							System.out.println(" By Nnamdi Onyemelukwe ");
							System.out.println(" ");
							if(CNT == 0 )
							{
								System.out.println("Sorry there are no team loaded, Press enter to contiune");
								enter = in.nextLine();
								break;
								
							}
							
							for(I=1; I<=CNT; I++) {
								
								System.out.println(I+" ) "+T[I][1]);
							}
							System.out.println("Enter the number to delete or, / for menu"); 
							enter = in.nextLine();
							if( enter.equals("/"))
								{
								flag = 1;
								break;
								}
							try {
								j = Integer.parseInt(enter);
							}
							catch(Exception err) {
								System.out.println("You have entereed a Invalid response ");
								j = 0;

						}
						if(j>=1 && j<=CNT) {
							for(I=j; I<=CNT; I++) {
								T[I][1] = T[I + 1][1];
								T[I][2] = T[I + 1][2];
								T[I][3] = T[I + 1][3];
							}
							CNT = CNT-1;
							
							
						}
						
						else {
							System.out.println(" ");
							System.out.println(" Invalid Number ");
							System.out.println("  ");
							
							System.out.println("Press enter to continue"); 
							enter = in.nextLine();
						}
						}
						break;
							
					
					case 4:
						cls();
						System.out.println(" Display Team Stats  ");
						System.out.println(" By Nnamdi Onyemelukwe");
						System.out.print(" This will display each of the teams with the wins, losses, and percentage for each team. ");
						System.out.println();
						if(CNT == 0 )
						{
							System.out.println("Sorry there are no team loaded, Press enter to contiune");
							enter = in.nextLine();
							break;
							
						}
						System.out.printf("%30s %20s %20s %20s","Team Name", "Wins", "Loses", "Percent");
						System.out.println();
						for(I = 1;I <= CNT;I = I + 1) {
							System.out.printf("%30s %20s %20s", T[I][1], T[I][2], T[I][3]);
							try {
								TW = Integer.parseInt(T[I][2]);
							}
							catch(Exception err) {
								System.out.println();
								System.out.println("Sorry There is a Invalid entry of ("+T[I][2]+")in the wins column");
								System.out.println("Press enter to continue"); 
								enter = in.nextLine();
								break;
							}
							TL = Integer.parseInt(T[I][3]);
							if(TW + TL == 0)
							{
								System.out.printf("%20s","N/A");
							
						}
							else
							{
								System.out.printf("%20d", TW*100/(TW+TL));
							}
							System.out.println();
						}
						System.out.println();
						System.out.println();
						System.out.println("Press Enter to continue");
						enter = in.nextLine();
						break;
					case 5:
						cls();
						System.out.println("");
						System.out.println("by Nnamdi Onyemelukwe");
						System.out.println(" ");
						if(CNT == 0 )
						{
							System.out.println("Sorry there are no team loaded, Press enter to contiune");
							enter = in.nextLine();
							break;
							
						}
						
						for(I=1; I<=CNT; I++) {
							
							System.out.println(I+" ) "+T[I][1]);
						}
						System.out.println("Enter the first team or, / for menu"); 
						enter = in.nextLine();
						if( enter.equals("/"))
							{
							flag = 1;
							break;
							}
						try {
							j = Integer.parseInt(enter);
						}
						catch(Exception err) {
							System.out.println("You have entereed a Invalid response ");
							enter = in.nextLine();
							break;
					}
						System.out.println("Enter the Second team or, / for menu"); 
						enter = in.nextLine();
						if( enter.equals("/"))
							{
							flag = 1;
							break;
							}
						try {
							x = Integer.parseInt(enter);
						}
						catch(Exception err) {
							System.out.println("You have entereed a Invalid response ");
							enter = in.nextLine();
							break;
					}
						if(j == x)
						{
							System.out.println("Invalid, team cannont play itself, Press enter to continue ");
							enter = in.nextLine();
							break;
						}
						W = Integer.parseInt(T[j][2]);
						L = Integer.parseInt(T[j][3]);
						cow1 = (((Math.random()*CNT + Math.random()*CNT*W)-(Math.random()*CNT + Math.random()*CNT*L))*3)+7;
						W = Integer.parseInt(T[x][2]);
						L = Integer.parseInt(T[x][3]);
						cow2 = (((Math.random()*CNT + Math.random()*CNT*W)-(Math.random()*CNT + Math.random()*CNT*L))*3)+7;
						if(cow1 > cow2)
						{
							System.out.println("The winning team is  " +T[j][1]+" with a chance of winning value of " +cow1);
							System.out.println("The Losing team is  " +T[x][1]+" with a chance of winning value of " +cow2);
						}
						else
						{
							System.out.println("The winning team is  " +T[x][1]+" with a chance of winning value of " +cow2);
							System.out.println("The Losing team is  " +T[j][1]+" with a chance of winning value of " +cow1);
						}
 
 
						System.out.println("Here are your results , Press enter to contiune ");
						enter = in.nextLine();
						
						break;
						
					
					case 6:
						cls();
						System.out.println("Save Data");
						System.out.println(" ");
						if(CNT == 0 )
						{
							System.out.println("Sorry there are no team loaded, Press enter to contiune");
							enter = in.nextLine();
							break;
							
						}
						System.out.println("saving data carefully"); 
						PrintWriter questsout = new PrintWriter("football.txt");
						questsout.println(CNT);
						for (I=1;I<=CNT;I++) {
							questsout.println(T[I][1]);
							questsout.println(T[I][2]);
							questsout.println(T[I][3]);
							
							}
							questsout.close();
							System.out.println("Press enter to return to the menu");
							enter = in.nextLine();
							break;
					case 7:						
							cls();
							System.out.println("Load Data");
							System.out.println(" ");
							System.out.println("Loading data carefullly");
							File fin = new File("football.txt");
							Scanner filein = new Scanner(fin);
							d[0] = filein.nextLine();
							CNT = Integer.parseInt(d[0]);
							for(I=1; I<=CNT; I++) {
								T[I][1] = filein.nextLine();
								T[I][2] = filein.nextLine();
								T[I][3] = filein.nextLine();
							}
							filein.close();
							System.out.println("Loading is complete: Click enter for the menu");
							
							enter = in.nextLine();							
							break;
					case 8:
						System.out.println("Thank you for using this program");
					default:
						System.out.println("Invalid input, Press enter to continue.");
						enter = in.nextLine();
				}
				
			}while (input != 8);
			in.close(); }  
			
			private static int[] percent(String[] w2, String[] l2) {
			return null;
		}

			public static void cls() 
			{
				for (int i=1; i<=50; i++)
				{
					System.out.println();
				}
	}
		

	

}
