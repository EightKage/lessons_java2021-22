package lesson;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Quiz_Gen1 {

	private static final String[] d = null;

	public static void main(String[] args) throws FileNotFoundException {
		Scanner in = new Scanner(System.in);
		int input = 0;
		int flag = 0;
		int CNT = 0; //counter for the number of questions that have been entered
		int I = 0;
		int TQ = 0; //total question
		int CQ = 0; //correct question
		int j = 0;
		int x = 0;
		int y = 0;
		int flagp = 0;
		int [] p =new int [5];
		boolean loop = true;
		String enter = "";
		String [] q = new String [101];
		String [] ca = new String [101];
		String [] a1 = new String [101];
		String [] a2 = new String [101];
		String [] a3 = new String [101];
		String [] d = new String [6];

		do
		{
			cls();
			System.out.println("Quiz Generating Program");
			System.out.println("by Nnamdi Onyemelukwe");
			System.out.println(" ");
			System.out.println("Enter one of the following commands");
			System.out.println("1 -> Add Questions");
			System.out.println("2 -> Edit Questions");
			System.out.println("3 -> Delete Question");
			System.out.println("4 -> Practice");
			System.out.println("5 -> Report Card");
			System.out.println("6 -> Save Data");
			System.out.println("7 -> Load Data");
			System.out.println("8 -> Quit");
			System.out.println(" ");
			System.out.print("Enter your option: ");
			input = in.nextInt();
			in.nextLine();
			System.out.println(" ");
			switch (input)
			{
				case 1:
					do
					{
						cls();
						System.out.println("Add Questions");
						System.out.println(" By: Nnamdi Onyemelukwe");
						System.out.println();
						System.out.println("Enter a question,or click / for menu"); 
						enter = in.nextLine();
						if(enter.equals("/"))
							{
							flag = 1; 
							break;

							}
					d[0] = enter;
					System.out.println();
					System.out.println("Enter the correct Answer, or / for the Main Menu: ");
					enter = in.nextLine();
					if (enter.equals("/")) {
						flag = 1;
					break;
					}
					d[1] = enter;
					System.out.println();
					System.out.println("Enter the first Wrong answer, or / for the Main Menu: ");
					enter = in.nextLine();
					if (enter.equals("/")) {
						flag = 1;
					break;
					}
					d[2] = enter;
					System.out.println();
					System.out.println("Enter the second Wrong answer, or / for the Main Menu: ");
					enter = in.nextLine();
					if (enter.equals("/")) {
						flag = 1;
					break;
					}
					d[3] = enter;
					System.out.println();
					System.out.println("Enter the third Wrong answer, or / for the Main Menu: ");
					enter = in.nextLine();
					if (enter.equals("/")) {
						flag = 1;
					break;
					}
					d[4] = enter;
					}while(flag != 1);
							
				case 2:
					do
					{
						cls();
						System.out.println("Edit Questions");
						System.out.println("By Nnamdi Onyemelukwe ");
						System.out.println();
						for(I = 1; I<=CNT; I=I+1) {
							System.out.println(I + ")" + q[I]);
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

							System.out.println(q[j]);
							enter = in.nextLine();
							if (enter.equals(""))
							{
							q[j] = q[j];
							}
							else
							{
							q[j] = enter;
							}
							System.out.println(ca[j]);
							enter = in.nextLine();
							if (enter.equals(""))
							{
							ca[j] = ca[j];
							}
							else
							{
							ca[j] = enter;
							}
							System.out.println(a1[j]);
							enter = in.nextLine();
							if (enter.equals(""))
							{
							a1[j] = a1[j];
							}
							else
							{
							a1[j] = enter;
							}
							System.out.println(a2[j]);
							enter = in.nextLine();
							if (enter.equals(""))
							{
							a2[j] = a2[j];
							}
							else
							{
							a2[j] = enter;
							}
							System.out.println(a3[j]);
							enter = in.nextLine();
							if (enter.equals(""))
							{
							a3[j] = a3[j];
							}
							else
							{
							a3[j] = enter;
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
						System.out.println("Delete Questions");
						System.out.println(" By Nnamdi Onyemelukwe ");
						System.out.println(" ");
						
						for(I=1; I<=CNT; I++) {
							
							System.out.println(I+" ) "+q[I]);
						}
						System.out.println("Press enter to delete or, / for menu"); 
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
						break;

					}
					if(j>=1 && j<=CNT) {
						for(I=j; I<=CNT; I++) {
							q[I] = q[I+1];
							ca[I] = ca[I+1];
							a1[I] = a1[I+1];
							a2[I] = a2[I+1];
							a3[I] = a3[I+1];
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
					}break;
						
																	
				case 4:
					loop = true;
					do {
					cls();
					System.out.println("Quiz Generating Program");
					System.out.println("by Nnamdi Onyemelukwe");
					System.out.println(" ");
					x = (int) (Math.random()* CNT + 1);
					System.out.println("x ="+x);
					System.out.println("cnt =" +CNT);
						d[0]=q[x];
						d[1]=ca[x];
						d[2]=a1[x];
						d[3]=a2[x];
						d[4]=a3[x];
						for(I =1; I<=4;I=I+1) {
							p[I]=0;
							
						}
						I=1;
						do {
						
						y = (int) (Math.random()* 4 + 1);
							flagp = 0;
							for(j=1; j<I; j=j+1) {
								if(p[j] == y) {
									flagp = 1;
								}
							}
							if(flag == 0) {
								p[I] = y;
								I = I + 1;
							}
						}while(flag != 1);
					System.out.println("Question:  "+q[x]);
					for(I=1; I<=4;I=I+1) {
						System.out.println(I + ".)" +d[p[I]]);
					}
					System.out.println("Enter the number of correct answers (1-4)");
					enter = in.nextLine();
					try {
						j = Integer.parseInt(enter);
					}
					catch(Exception err) {
						System.out.println("The response you have entered is Invalid");

					}
					if(p[j] == 1) {
						System.out.println("Congrats");
						TQ = TQ + 1;
						CQ = CQ + 1;
						

					}
					else {
						System.out.println("Incorrect");
						System.out.println("The correct answer is: "+d[1]);
						TQ = TQ + 1;

					}
					System.out.println("Click / for the menu, Enter for another question");
					
					enter = in.nextLine();
					if(enter.equals("/"))
					{
						loop = false;
					}
			}while(loop);
		
					break;
					
				case 5:
					do
					{
						cls();
						System.out.println("Report Card");
						System.out.println("by Nnamdi Onyemelukwe");
						System.out.println();
						        System.out.printf("%20s %20s %20s %20s","Correct","Wrong","Total","Percent");
						        System.out.println();
						        System.out.printf("%20d %20d %20d",CQ,(TQ-CQ),TQ);
						        if(TQ==0)
						        {
						        System.out.printf("%20s", "N/A");
						        }
						        if(TQ!=0)
						        {
						        System.out.printf("%20d", (CQ*100)/TQ);
						        }
						        System.out.println();
						        System.out.println();
						System.out.println("Press Enter to return to the menu.");
						enter = in.nextLine();
						System.out.println("Press enter to continue, for menu"); 
						enter = in.nextLine();
						if( enter.equals("/"))
							{
							flag = 5; 
							}
							break;
					} while (flag != 5);
				case 6:
					cls();
					System.out.println("Save Data");
					System.out.println(" ");
					System.out.println("saving data carefully"); 
					PrintWriter questsout = new PrintWriter("questions.txt");
					questsout.println(CNT);
					for (I=1;I<=CNT;I++) {
						questsout.println(q[I]);
						questsout.println(ca[I]);
						questsout.println(a1[I]);
						questsout.println(a2[I]);
						questsout.println(a3[I]);
						}
						questsout.close();
						System.out.println("Press enetr to return to the menu");
						enter = in.nextLine();
						break;
				case 7:
					
					
						cls();
						System.out.println("Load Data");
						System.out.println(" ");
						System.out.println("Loading data carefullly");
						File fin = new File("questions.txt");
						Scanner filein = new Scanner(fin);
						q[0] = filein.nextLine();
						CNT = Integer.parseInt(q[0]);
						for(I=1; I<=CNT; I++) {
							q[I] = filein.nextLine();
							ca[I] = filein.nextLine();
							a1[I] = filein.nextLine();
							a2[I] = filein.nextLine();
							a3[I] = filein.nextLine();

						}
						filein.close();
						System.out.println("Loading is complete: Click enter for the menu");
						
						enter = in.nextLine();							
					break;
				case 8:
					System.out.println("Thank you for using this program");
				default:
					System.out.println("Choice must be a value between 1 and 8.");
					System.out.println("Please enter to continue.");
					enter = in.nextLine();
			}
			
		} while (input != 8);
		in.close(); }  
		
		public static void cls() 
		{
			for (int i=1; i<=50; i++)
			{
				System.out.println();
			}
		}
		
		
		}
				


