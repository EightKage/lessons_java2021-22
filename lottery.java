package lesson;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.Scanner;

public class lottery {

		private static final String[] d = null;

		public static void main(String[] args) throws FileNotFoundException {
			Scanner in = new Scanner(System.in);
			int input = 0;
			int input1 = 0;
			int flag = 0;
			int CNT = 0; //counter for the number of teams that have been entered
			int I = 0;
			int TW = 0; //total wins
			int TL = 0; //total games
			int j = 0;       //First Team 
			int x = 0;       //Second Team
			double cow1 = 0;
			double cow2 = 0;
			int col = 0;
			int k = 0;
			int n = 0;
			double r = 0;
			int L = 0;
			int y = 0;
			int l= 0;
			int s= 0; //start
			int e= 0; //end
			int w= 0;
			int row= 0;

			int flagp = 0;
			int [] p =new int [5];
			boolean loop = true;
			String enter = "";
			
			String [] [] T = new String [1001][7];
			String [] d = new String [6];
			int [] a = new int [6];
			int [] t = new int [12];
			int [] hm= new int [12];
			int [] numc= new int [31];


			do
			{
				cls();
				System.out.println(" ");
				System.out.println("Treasure Hunt");
				System.out.println("by Nnamdi Onyemelukwe");
				System.out.println(" ");
				System.out.println("Enter one of the following commands");
				System.out.println("1 -> Enter Numbers");
				System.out.println("2 -> Edit Numbers");
				System.out.println("3 -> Delete Numbers");
				System.out.println("4 -> Generate Game Cards");
				System.out.println("5 -> Display option");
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
							System.out.println("Add Numbers");
							System.out.println(" By: Nnamdi Onyemelukwe");
							System.out.println();
							System.out.println("Enter The numbers Name , or click / for menu"); 
							enter = in.nextLine();
							if(enter.equals("/"))
								{
								loop = false; 
								break;

								}
							d[0] = enter;
							for(I=1; I<=5; I=I+1) {
								System.out.println();
								if(I == 1) {
									System.out.println("Enter the number of 1st winners numbers for "+ d[0]+", or / for the Main Menu: ");
								}
								if(I == 2) {
									System.out.println("Enter the number of 2nd winners numbers for "+ d[0]+", or / for the Main Menu: ");
								}
								if(I == 3) {
									System.out.println("Enter the number of 3rd winners numbers for "+ d[0]+", or / for the Main Menu: ");
								}
								if(I == 4) {
									System.out.println("Enter the number of 4th winners numbers for "+ d[0]+", or / for the Main Menu: ");
								}
								if(I == 5) {
									System.out.println("Enter the number of 5th winners numbers for "+ d[0]+", or / for the Main Menu: ");
								}
								

							}
							System.out.println();
						enter = in.nextLine();
						if (enter.equals("/")) {
							flag = 1;
							break;
						}
						try {
							p[0] = Integer.parseInt(enter);
						}
						catch(Exception err) {
							System.out.println("you have entered a Invalid response, press enter to restart ");
							enter = in.nextLine();
							I=I-1;
							if(enter.equals("/"))
							{
							loop = false; 
							break;

							}
							
						}
						d[I] = enter;
						for(j=1;j<I;j=j+1) {
							if(d[I].contentEquals(d[j])) {
								System.out.println("you have entered a Invalid response, press enter to restart ");
								enter = in.nextLine();
								I=I-1;
							}
						}
						
						j=1;
						do {
							flag = 0;
							for(I = 4;I>=j;I=I+1) {
								if(d[I].compareTo(d[I+1])>0) {
									d[7]=d[I];
									d[I]=d[I+1];
									d[I+1]=d[7];
									flag=I;
								}
							}
							j=flag;
						}while(flag != 0);
						
						CNT = CNT + 1;
						for(col = 1;col <= 6;col=col+1) {
							T[CNT][col]=d[col-1];
							
						}
						
						}while(flag != 1);             // end do loop for CASE 1
						break;
						
								
					case 2:
						do {
							cls();
							System.out.println("Edit Numbers");
							System.out.println("By Nnamdi Onyemelukwe ");
							System.out.println();
							if(CNT == 0 )
							{
								System.out.println("Sorry there are no team loaded, Press enter to contiune");
								enter = in.nextLine();
								break;
								
							}
							
							System.out.print("Enter a part or all of the data you wish to delete / for the menu");
							System.out.println("Press enter to continue, / for menu"); 
							enter = in.nextLine();
							if( enter.equals("/"))
								{
								flag = 1;
								break;
								}
							try {
								j=Integer.parseInt(enter);
								

							}
							catch(Exception err) {
								System.out.println("You have entered a Invalid response");
								j = 0;
							}
							for(I=1; I<=CNT; I=I+1)
							if(T[I][1].contains(enter)) {
								System.out.println(I + ")" + T[I][1]);
								d[0] = in.nextLine();
								if(d[0].equals("y") || d[0].equals("Y")) {
									flagp=1;
									I=CNT;
								}
							}
							if(flagp == 0) {
								System.out.println("Sorry there are no items loaded, Press enter to contiune");
								d[0] = in.nextLine();
							}
							j=flagp;
							if(j>=1 && j<=CNT) {
								for(k=1;k<=6;k=k+1) {
									T[I][k] = T[I+1][k];
								}
							}
							CNT=CNT-1;
						}while(flag != 2);
						break;					
						
					case 3:
						flag = 0;
						while (flag == 0) 
						{	
							cls();
							System.out.println("Delete Numbers");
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
						
					case 5:
						do
						{
							cls();
							System.out.println("Generate Game Cards");
							System.out.println("By:Nnamdi Onyemelukwe");
							System.out.println();
							System.out.println("1-> Random Number Selection");
							System.out.println("2-> Hot Number Selection");
							System.out.println("3-> Cold Number Selection");
							System.out.println("4-> Return to Main Menu");
							System.out.println();
							System.out.print("Enter your option (1-4): ");
							d[0] = in.nextLine();
							try {									// for making sure users dont break programs
								input = Integer.parseInt(d[0]);
								
							}
							catch(Exception err)
							{
								input = 5;
							}
							in.nextLine();
							System.out.println();
							switch (input1)
							{
							case 1: 
								//Random Number
								cls();
								System.out.println("Random Number Selection");
								System.out.println("By:Nnamdi Onyemelukwe");
								System.out.println();
								for (I=1;I<=11;I++)
								{
									r = Math.random();
									t[0]= (int)(r*30+1);
									flag= 0;
									for (j=1;j<I;j++)
									{
										if (T[j]==T[0])
										{
											j=I;
											I--;
											flag= 1;
										}
									}
									if (flag==0)
									{
										T[I]= T[0];
									}	
								}
								System.out.println("These are the 11 random numbers that you should play: ");
								System.out.println();
								System.out.print("  ");
					        	for (I=1;I<=11;I++)
								{
					        		System.out.printf("%10s","Num "+I);
								}
				        		System.out.println();
					        	for (I=1;I<=11;I++)
								{
					        		System.out.printf("%10d",t[I]);
								}
					        	System.out.println();
					        	System.out.println();
					        	//Generate cards
					        	for (k=1;k<=3;k++)
					        	{
					        		a[4] = t[10];
					        		a[5]= t[11];
					        		for(L=1;L<=3;L++)
					        		{
					        			a[L]= t[(3*k-2)+(L-1)];
					        		}
									j=1;
									do 
									{
										flag= 0;
										for (I=4;I>=j;I--)
										{
											if(a[I]>a[I+1])
											{
												a[0]= a[I];
												a[I]= a[I+1];
												a[I+1]= a[0];
												flag= I;
											}
										}
										j=flag;
									}while (flag!=0);
									System.out.println("Game " + k + ": " + a[1] + ", " + a[2] + ", " + a[3] + ", " + a[4] + ", " + a[5]);
					        	}
					        	System.out.println();
								System.out.println("Press enter to return to the menu");
								enter= in.nextLine();
								break;
							case 2:
								//Hot Numbers
								cls();
								System.out.println("Hot Number Selection");
								System.out.println("By:Nnamdi Onyemelukwe");
								System.out.println();
								for (I=0;I<=11;I++)
								{
									t[I]= 0;
									hm[I]= 0;
								}
								for (I=1;I<=30;I++)
								{
									numc[I]= 0;
								}
								if (CNT<10)
								{
									System.out.println("ERROR! You did not input enough data, please try the random number generator");
									System.out.println();
									System.out.println("Press enter to continue");
									enter= in.nextLine();
									break;
								}
								e= CNT; //last drawing
								s= CNT-9; //first drawing 
								for (row=s;row<=e;row++)
								{
									for (x=2;x<=6;x++)
									{
										w = Integer.parseInt(T[row][x]);
										numc[w]= numc[w]+1;
									}
								}
								//insertion sort
								for (I=1;I<=30;I++)
								{
									for (j=1;j<=11;j++)
									{
										if (numc[I]>hm[j])
										{
											for (k=10;k>=j;k--)
											{
												hm[k+1]= hm[k];
												T[k+1]= T[k];
											}
											hm[j]= numc[I];
											t[j]= I;
											j= 11;
										}
									}
								}
								System.out.println("These are the 11 hot numbers that you should play: ");
								System.out.println();
								System.out.print("  ");
					        	for (I=1;I<=11;I++)
								{
					        		System.out.printf("%10s","Num "+I);
								}
				        		System.out.println();
					        	for (I=1;I<=11;I++)
								{
					        		System.out.printf("%10d",t[I]);
								}
					        	System.out.println();
					        	System.out.println();
					        	for (k=1;k<=3;k++)
					        	{
					        		a[4] = t[10];
					        		a[5]= t[11];
					        		for(L=1;L<=3;L++)
					        		{
					        			a[L]= t[(3*k-2)+(L-1)];
					        		}
									j=1;
									do {
										flag= 0;
										for (I=4;I>=j;I--)
										{
											if(a[I]>a[I+1])
											{
												a[0]= a[I];
												a[I]= a[I+1];
												a[I+1]= a[0];
												flag= I;
											}
										}
										j=flag;
									}while (flag!=0);
									System.out.println("Game " + k + ": " + a[1] + ", " + a[2] + ", " + a[3] + ", " + a[4] + ", " + a[5]);
					        	}
					        	System.out.println();
								System.out.println("Press enter to return to the menu");
								enter= in.nextLine();
								break;
							case 3:
								//Cold Numbers
								cls();
								System.out.println("Cold Number Selection");
								System.out.println("By:Nnamdi Onyemelukwe");
								System.out.println();
								for (I=0;I<=11;I++)
								{
									t[I]= 0;
									hm[I]= 10;
								}
								for (I=1;I<=30;I++)
								{
									numc[I]= 0;
								}
								if (CNT<10)
								{
									System.out.println("ERROR! You did not input enough data, please try the random number generator");
									System.out.println();
									System.out.println("Press enter to continue");
									enter= in.nextLine();
									break;
								}
								e= CNT; //last drawing
								s= CNT-9; //first drawing 
								for (row=s;row<=e;row++)
								{
									for (x=2;x<=6;x++)
									{
										w= Integer.parseInt(T[row][x]);
										numc[w]= numc[w]+1;
									}
								}
								//insertion sort
								for (I=1;I<=30;I++)
								{
									for (j=1;j<=11;j++)
									{
										if (numc[I]<hm[j])
										{
											for (k=10;k>=j;k--)
											{
												hm[k+1]= hm[k];
												t[k+1]= t[k];
											}
											hm[j]= numc[I];
											t[j]= I;
											j= 11;
										}
									}
								}
								System.out.println("These are the 11 cold numbers that you should play: ");
								System.out.println();
								System.out.print("  ");
					        	for (I=1;I<=11;I++)
								{
					        		System.out.printf("%10s","Num "+I);
								}
				        		System.out.println();
					        	for (I=1;I<=11;I++)
								{
					        		System.out.printf("%10d",t[I]);
								}
					        	System.out.println();
					        	System.out.println();
					        	//Generate cards
					        	for (k=1;k<=3;k++)
					        	{
					        		a[4] = t[10];
					        		a[5]= t[11];
					        		for(L=1;L<=3;L++)
					        		{
					        			a[L]= t[(3*k-2)+(L-1)];
					        		}
									j=1;
									do 
									{
										flag= 0;
										for (I=4;I>=j;I--)
										{
											if(a[I]>a[I+1])
											{
												a[0]= a[I];
												a[I]= a[I+1];
												a[I+1]= a[0];
												flag= I;
											}
										}
										j=flag;
									}while (flag!=0);
									System.out.println("Game " + k + ": " + a[1] + ", " + a[2] + ", " + a[3] + ", " + a[4] + ", " + a[5]);
					        	}
					        	System.out.println();
								System.out.println("Press enter to return to the menu");
								enter= in.nextLine();
								break;
							case 4:
								//Main Menu
								break;
							}
						}while (input != 4);
						break;



						
				
					case 6:
						do {
							cls();
							System.out.println("Save Data");
							System.out.println(" ");
							if(CNT == 0 )
							{
								System.out.println("Sorry there are no items loaded, Press enter to contiune");
								enter = in.nextLine();
								break;
								
							}
							System.out.println("saving data carefully"); 
							PrintWriter questsout = new PrintWriter("treasure.txt");
							questsout.println(CNT);
							for (I=1;I<=CNT;I++) {
								questsout.println(T[I][1]);
								questsout.println(T[I][2]);
								questsout.println(T[I][3]);
								questsout.println(T[I][4]);
								questsout.println(T[I][5]);
								questsout.println(T[I][6]);
								
								}
								questsout.close();
								System.out.println("Press enter to return to the menu");
								enter = in.nextLine();
								break;
						}while(flag != 6);
						break;
					case 7:
						do {
							cls();
							System.out.println("Load Data");
							System.out.println(" ");
							System.out.println("Loading data carefullly");
							File fin = new File("treasure.txt");
							Scanner filein = new Scanner(fin);
							d[0] = filein.nextLine();
							CNT = Integer.parseInt(d[0]);
							for(I=1; I<=CNT; I++) {
								T[I][1] = filein.nextLine();
								T[I][2] = filein.nextLine();
								T[I][3] = filein.nextLine();
								T[I][4] = filein.nextLine();
								T[I][5] = filein.nextLine();
								T[I][6] = filein.nextLine();
							}
							filein.close();
							System.out.println("Loading is complete: Click enter for the menu");
							
							enter = in.nextLine();							
							break;
							
						}while(flag != 7);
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

