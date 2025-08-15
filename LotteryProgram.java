package lesson;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class LotteryProgram {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		//Scanner
		Scanner in = new Scanner(System.in);
		//arrays (1001)		
		String [][] n= new String [1001][7];
		String [] d= new String [8];
		int [] a = new int [6];
		int [] t= new int [12];
		int [] hm= new int [12];
		int [] numc= new int [31]; 
		//integers
		int cnt = 0; //count
		int i= 0; //loop variable
		int x= 0; //add 
		int input= 0;
		int input1 = 0;
			
		int j= 0; //edit and delete
		int flag= 0; //flag
		int flags= 0; //flags
		int k= 0; //edit and delete
		int l= 0;
		int s= 0; //start
		int e= 0; //end
		int w= 0;
		int row= 0;
		double r= 0; //random number
		double y= 0.0;
		String enter= ""; 
		boolean loop= true;
		cls(); //clearing the screen
		do
		{
			cls();
			//title credits
			System.out.println("X Marks the Spot");
			System.out.println("By: Nnamdi Onyemelukwe");
			System.out.println();
			//main menu
			System.out.println("Welcome to the Main Menu");
			System.out.println();
			System.out.println("1-> Enter Numbers");
			System.out.println("2-> Edit Numbers");
			System.out.println("3-> Delete Numbers");
			System.out.println("4-> View Numbers");
			System.out.println("5-> Generate Game Cards");
			System.out.println("6-> Save Numbers");
			System.out.println("7-> Load Numbers");
			System.out.println("8-> Quit");
			System.out.println();
			System.out.print("Enter your option (1-8): ");
			try
			{
				input = in.nextInt();
			}
			catch (Exception err)
			{
				System.out.println();
				System.out.println("Invalid Input");
			}
			in.nextLine();
			System.out.println();
			switch (input)
			{
			case 1: 
				//Enter Numbers
				//DONT FORGET TO SORT THE DATA NUMERICALLY
				loop= true;
				do
				{
					cls();
					System.out.println("Enter Numbers");
					System.out.println("By:Nnamdi Onyemelukwe");
					System.out.println();
					System.out.println("You have entered "+cnt+" dates");
					System.out.println("The last date entered was: "+n[cnt][1]);
					System.out.println();
					//date (d[0])
					System.out.print("Enter a date for your numbers, or hit '/' for the main menu: ");
					enter= in.nextLine();
					if (enter.equals("/"))
					{
						loop= false;
						break;
					}
					d[0]= enter;
					for (i=1;i<=5;i++)
					{
						System.out.println();
						if (i==1)
						{
							//1st number
							System.out.print("Enter the first number for "+d[0]+": ");
						}
						if (i==2)
						{
							//2nd number
							System.out.print("Enter the second number for "+d[0]+": ");
						}
						if (i==3)
						{
							//3rd number
							System.out.print("Enter the third number for "+d[0]+": ");	
						}
						if (i==4)
						{
							//4th number
							System.out.print("Enter the fourth number for "+d[0]+": ");
						}
						if (i==5)
						{
							//5th number
							System.out.print("Enter the fifth number for "+d[0]+": ");
						}
						enter= in.nextLine();
						if (enter.equals("/"))
						{
							loop= false;
							break;
						}
						try
						{
							input = Integer.parseInt(enter);
						}
						catch (Exception err)
						{
							System.out.println();
							System.out.print("Invalid Input! Press enter to retry or hit '/' for the main menu");
							enter= in.nextLine();
							i--;
							if (enter.equals("/"))
							{
								loop= false;
								break;
							}
						}
						d[i]= enter;
						//Check for repeating numbers
						//Making sure the user enters a correct value
							for (j=1;j<i;j++)
							{
								if (d[i].equals(d[j]))
								{
									System.out.println();
									System.out.println("Invalid Input! This number has already been entered, press enter to try again :)");
									enter= in.nextLine();
									i--;
								}
							}
						}
						// end of the loop for entering numbers
						//Sorting the numbers in numeric order
						//reverse bubble sort
						for(i=1;i<=5;i=i+1)
						{
							a[i] = Integer.parseInt(d[i]);
						}
						j=1;
						do 
						{
							flag = 0;
							for (i = 4;i>=j;i=i-1)
							{
								if(a[i]>a[i+1])
								{
									a[0]= a[i];
									a[i]= a[i+1];
									a[i+1]= a[0];
									flag= i;
								}
							}
							j=flag;
						}while (flag!=0);
						//changing the array to a string array
							for(i=1;i<=5;i=i+1)
							{
								d[i] = Integer.toString(a[i]);
							}
							cnt++;
							for(x=1;x<=6;x++)
							{
								n[cnt][x]=d[x-1];
							}
				}while (loop==true);
				break;
			case 2:
				//Edit Numbers
				loop= true;
				do
				{
					cls();
					System.out.println("Edit Numbers");
					System.out.println("By:Nnamdi Onyemelukwe ");
					System.out.println();
					System.out.print("Enter a part or all of the date you wish to edit, or hit '/' for the main menu: ");
					enter= in.nextLine();
					if (enter.equals("/"))
					{
						loop= false;
						break;
					}
					flag=0;
		        	for (i=1;i<=cnt;i++)
		        	{
		        		if(n[i][1].contains(enter))
		        		{
		        			System.out.println();
							System.out.println(i+") "+n[i][1]);
							System.out.println();
							System.out.print("Is this the correct date to edit? If yes please type 'Y', if no press enter: ");
							d[0]= in.nextLine();
							if (d[0].equals("y")||(d[0].equals("Y")))
							{
								flag= i;
								i= cnt;
							}
		        		}
		        	} 
		        	//flag is now the row number to be deleted
		        	if (flag==0)
		        	{
		        		System.out.println();
		        		System.out.println("No item found to edit, press enter to continue.");
		        		d[0]= in.nextLine();
		        	}
		        		j=flag;
						if (j>=1&&j<=cnt)
						{
							System.out.println();
							System.out.println("Your current data is:");
							System.out.println();
							System.out.printf("%10s", "Date");
				        	for (i=1;i<=5;i++)
							{
				        		System.out.printf("%10s", "#"+i);
							}
			        		System.out.println();
				        	for (i=1;i<=6;i++)
							{
				        		System.out.printf("%10s", n[j][i]);
							}
				        	System.out.println();
							System.out.println();
							System.out.println("Press enter to accept the original value or re-enter the correct value for the date: "+n[j][1]);
							System.out.print("New Date: ");
							enter= in.nextLine();
							if (enter.equals(""))
							{
								n[j][1]= n[j][1];
							}
							else
							{
								n[j][1]= enter;
							}
							//edit begins here
							d[0]= n[j][1];
							for(i=1;i<=5;i++)
							{
								d[i]=n[j][i+1];
							}
							System.out.println();
							System.out.print("Press enter to accept the original value or re-enter the correct value for the numbers");
							System.out.println();
							for(i=1;i<=5;i++)
							{
								System.out.println();
								if (i==1)
								{
									System.out.print("The first number for "+d[0]);
									System.out.println();
								}
								if (i==2)
								{
									System.out.print("The second number for "+d[0]);
									System.out.println();
								}
								if (i==3)
								{
									System.out.print("The third number for "+d[0]);
									System.out.println();
								}
								if (i==4)
								{
									System.out.print("The fourth number for "+d[0]);
									System.out.println();
								}
								if (i==5)
								{
									System.out.print("The fifth number for "+d[0]);
									System.out.println();
								}
								System.out.println();
								System.out.print("The current value is: ");
								System.out.println(n[j][i+1]);
								System.out.print("New Value: ");
								enter= in.nextLine();
								d[i]= enter;
								try {
									input= Integer.parseInt(enter);
								}
								catch (Exception err)
								{
									d[i] = n[j][i+1];
								}
								//repeating numbers
								for (k=1;k<=5;k++)
								{
									if (d[i].equals(d[k])&&k!=i)
									{
										System.out.println();
										System.out.println("Invalid Input! This number has already been entered, press enter to try again :)");
										enter= in.nextLine();
										i--;
										k=5;
									}
								}
							}
							//numeric order
							for(i=1;i<=5;i++)
							{
								a[i] = Integer.parseInt(d[i]);
							}
							j=1;
							do 
							{
								flags= 0;
								for (i=4;i>=j;i--)
								{
									if(a[i]>a[i+1])
									{
										a[0]= a[i];
										a[i]= a[i+1];
										a[i+1]= a[0];
										flags= i;
									}
								}
								j= flags;
							}while (flags!=0);
							//array to string array
							for(i=1;i<=5;i++)
							{
								d[i]= Integer.toString(a[i]);
							}		
							for(x=1;x<=6;x++)
							{
								n[flag][x]=d[x-1];
							}
						}
						System.out.println();
						System.out.print("Press enter to continue, or hit '/' for the main menu: ");
						enter= in.nextLine();
						if (enter.equals("/"))
						{
							loop= false;
							break;
						}
					}while(loop==true);
					break;
			case 3:
				//Delete Numbers
				loop= true;
				do
				{
					cls();
					System.out.println("Delete Numbers");
					System.out.println("By:Nnamdi Onyemelukwe");
					System.out.println();
					System.out.print("Enter a part or all of the date you wish to delete, or hit '/' for the main menu: ");
					enter= in.nextLine();
					if (enter.equals("/"))
					{
						loop= false;
						break;
					}
					flag= 0;
					for (i=1;i<=cnt;i++)
					{
						if(n[i][1].contains(enter))
						{
							System.out.println();
							System.out.println(i+") "+n[i][1]);
							System.out.println();
							System.out.print("Is this the correct date to delete? If yes please type 'Y', if no press enter: ");
							d[0]= in.nextLine();
							if (d[0].equals("y")||d[0].equals("Y"))
							{
								flag= i;
								i= cnt;
							}
						}
					}
					//flag is now the row number to be deleted
					if (flag==0)
					{
						System.out.println();
						System.out.println("No item found to delete, press enter to continue");
						d[0]= in.nextLine();
					}
					j= flag;
					if (j>=1&&j<=cnt)
					{
						for (i=j;i<=cnt;i++)
						{
							for (k=1;k<=6;k++)
							{
								n[i][k]= n[i+1][k];
							}
						}
					cnt--;
					System.out.println();
					System.out.print("Press enter to continue, or hit '/' for the main menu: ");
					enter= in.nextLine();
					if (enter.equals("/"))
					{
						loop= false;
						break;
					}
					}
				}while(loop==true);
				break;
			case 4:
				//View Numbers
				cls();
				System.out.println("View Numbers");
				System.out.println("By:Nnamdi Onyemelukwe");
				System.out.println();
				if (cnt==0)
				{
					System.out.println("No numbers have been entered yet.");
					System.out.println();
				}
				loop= true;
				do
				{
					System.out.printf("%20s %10s %10s %10s %10s %10s", "Date", "1st #", "2nd #", "3rd #", "4th #", "5th #");
					System.out.println();
					System.out.println();
					if (cnt==0)
					{
						System.out.printf("%20s %10s %10s %10s %10s %10s", "N/A", "N/A", "N/A", "N/A", "N/A", "N/A");
						System.out.println();
					}
					for (row=1;row<=cnt;row++)
					{
						System.out.printf("%20s %10s %10s %10s %10s %10s",n[row][1],n[row][2],n[row][3],n[row][4],n[row][5],n[row][6]);
						if (row%10==0)
						{
							System.out.println();
							System.out.println();
							System.out.print("Press enter to see the next 10 numbers, or hit '/' for the main menu: ");
							enter= in.nextLine();
							if (enter.equals("/"))
							{
								loop= false;
								break;
							}
							cls();
							System.out.println("View Numbers");
							System.out.println("By:Nnamdi Onyemelukwe");
							System.out.println();
							System.out.printf("%20s %10s %10s %10s %10s %10s", "Date", "1st #", "2nd #", "3rd #", "4th #", "5th #");
							System.out.println();
						}
						System.out.println();
					}
					System.out.println();
					System.out.println("Press enter to return to the main menu");
					enter= in.nextLine();
					break;
				}while (loop==true);
				break;
			case 5:
				//Generate Game Cards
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
					try
					{
						input= in.nextInt();
					}
					catch (Exception err)
					{
						System.out.println();
						System.out.println("Invalid Input");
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
						for (i=1;i<=11;i++)
						{
							r= Math.random();
							t[0]= (int)(r*30+1);
							flag= 0;
							for (j=1;j<i;j++)
							{
								if (t[j]==t[0])
								{
									j=i;
									i--;
									flag= 1;
								}
							}
							if (flag==0)
							{
								t[i]= t[0];
							}	
						}
						System.out.println("These are the 11 random numbers that you should play: ");
						System.out.println();
						System.out.print("  ");
			        	for (i=1;i<=11;i++)
						{
			        		System.out.printf("%10s","Num "+i);
						}
		        		System.out.println();
			        	for (i=1;i<=11;i++)
						{
			        		System.out.printf("%10d",t[i]);
						}
			        	System.out.println();
			        	System.out.println();
			        	//Generate cards
			        	for (k=1;k<=3;k++)
			        	{
			        		a[4] = t[10];
			        		a[5]= t[11];
			        		for(l=1;l<=3;l++)
			        		{
			        			a[l]= t[(3*k-2)+(l-1)];
			        		}
							j=1;
							do 
							{
								flag= 0;
								for (i=4;i>=j;i--)
								{
									if(a[i]>a[i+1])
									{
										a[0]= a[i];
										a[i]= a[i+1];
										a[i+1]= a[0];
										flag= i;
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
						for (i=0;i<=11;i++)
						{
							t[i]= 0;
							hm[i]= 0;
						}
						for (i=1;i<=30;i++)
						{
							numc[i]= 0;
						}
						if (cnt<10)
						{
							System.out.println("ERROR! You did not input enough data, please try the random number generator");
							System.out.println();
							System.out.println("Press enter to continue");
							enter= in.nextLine();
							break;
						}
						e= cnt; //last drawing
						s= cnt-9; //first drawing 
						for (row=s;row<=e;row++)
						{
							for (x=2;x<=6;x++)
							{
								w= Integer.parseInt(n[row][x]);
								numc[w]= numc[w]+1;
							}
						}
						//insertion sort
						for (i=1;i<=30;i++)
						{
							for (j=1;j<=11;j++)
							{
								if (numc[i]>hm[j])
								{
									for (k=10;k>=j;k--)
									{
										hm[k+1]= hm[k];
										t[k+1]= t[k];
									}
									hm[j]= numc[i];
									t[j]= i;
									j= 11;
								}
							}
						}
						System.out.println("These are the 11 hot numbers that you should play: ");
						System.out.println();
						System.out.print("  ");
			        	for (i=1;i<=11;i++)
						{
			        		System.out.printf("%10s","Num "+i);
						}
		        		System.out.println();
			        	for (i=1;i<=11;i++)
						{
			        		System.out.printf("%10d",t[i]);
						}
			        	System.out.println();
			        	System.out.println();
			        	for (k=1;k<=3;k++)
			        	{
			        		a[4] = t[10];
			        		a[5]= t[11];
			        		for(l=1;l<=3;l++)
			        		{
			        			a[l]= t[(3*k-2)+(l-1)];
			        		}
							j=1;
							do {
								flag= 0;
								for (i=4;i>=j;i--)
								{
									if(a[i]>a[i+1])
									{
										a[0]= a[i];
										a[i]= a[i+1];
										a[i+1]= a[0];
										flag= i;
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
						for (i=0;i<=11;i++)
						{
							t[i]= 0;
							hm[i]= 10;
						}
						for (i=1;i<=30;i++)
						{
							numc[i]= 0;
						}
						if (cnt<10)
						{
							System.out.println("ERROR! You did not input enough data, please try the random number generator");
							System.out.println();
							System.out.println("Press enter to continue");
							enter= in.nextLine();
							break;
						}
						e= cnt; //last drawing
						s= cnt-9; //first drawing 
						for (row=s;row<=e;row++)
						{
							for (x=2;x<=6;x++)
							{
								w= Integer.parseInt(n[row][x]);
								numc[w]= numc[w]+1;
							}
						}
						//insertion sort
						for (i=1;i<=30;i++)
						{
							for (j=1;j<=11;j++)
							{
								if (numc[i]<hm[j])
								{
									for (k=10;k>=j;k--)
									{
										hm[k+1]= hm[k];
										t[k+1]= t[k];
									}
									hm[j]= numc[i];
									t[j]= i;
									j= 11;
								}
							}
						}
						System.out.println("These are the 11 cold numbers that you should play: ");
						System.out.println();
						System.out.print("  ");
			        	for (i=1;i<=11;i++)
						{
			        		System.out.printf("%10s","Num "+i);
						}
		        		System.out.println();
			        	for (i=1;i<=11;i++)
						{
			        		System.out.printf("%10d",t[i]);
						}
			        	System.out.println();
			        	System.out.println();
			        	//Generate cards
			        	for (k=1;k<=3;k++)
			        	{
			        		a[4] = t[10];
			        		a[5]= t[11];
			        		for(l=1;l<=3;l++)
			        		{
			        			a[l]= t[(3*k-2)+(l-1)];
			        		}
							j=1;
							do 
							{
								flag= 0;
								for (i=4;i>=j;i--)
								{
									if(a[i]>a[i+1])
									{
										a[0]= a[i];
										a[i]= a[i+1];
										a[i+1]= a[0];
										flag= i;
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
				//Save Numbers
				cls();
				System.out.println("Save Numbers");
				System.out.println("By:Nnamdi Onyemelukwe");
				System.out.println();
				System.out.println("Saving your numbers...");
				PrintWriter questsout= new PrintWriter("treasure.txt");
				questsout.println(cnt);
				for (row=1;row<=cnt;row++)
				{
					questsout.println(n[row][1]);
					questsout.println(n[row][2]);
					questsout.println(n[row][3]);
					questsout.println(n[row][4]);
					questsout.println(n[row][5]);
					questsout.println(n[row][6]);
				}
				questsout.close();
				System.out.println("Your numbers have been saved");
				System.out.println();
				System.out.println("Press enter for the Main Menu");
				enter= in.nextLine();
				break;
			case 7:
				//Load Numbers
				cls();
				System.out.println("Load Numbers");
				System.out.println("By:Nnamdi Onyemelukwe");
				System.out.println();
				System.out.println("Loading your numbers...");
				File fin= new File("treasure.txt");
				Scanner file= new Scanner(fin);
				d[1]= file.nextLine();
				cnt= Integer.parseInt(d[1]);
				for (row=1;row<=cnt;row++)
				{
					n[row][1]= file.nextLine();
					n[row][2]= file.nextLine();
					n[row][3]= file.nextLine();
					n[row][4]= file.nextLine();
					n[row][5]= file.nextLine();
					n[row][6]= file.nextLine();
				}
				file.close();
				System.out.println("Your numbers have been loaded");
				System.out.println();
				System.out.println("Press enter for the Main Menu");
				enter= in.nextLine();
				break;
			case 8:
				//Quit
				cls();
				System.out.println("Thank you for using my program, hopefully you've won the jackpot ;) Have a nice day!");
				break;
			default:
				cls();
				System.out.println("ERROR! Your choice must be a value between 1 and 8");
				System.out.println();
				System.out.println("Press enter to continue");
				enter= in.nextLine();
				break;
			}
	}
	while (input != 8);
	in.close();
	}

	public static void cls() 
	{
		for(int i=1;i<50;i=i+1)
        {
            System.out.println();
        }
	}

}


