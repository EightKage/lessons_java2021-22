package lesson;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.Scanner;


public class CharacterString {
	private static final String[] d = null;

	public static void main(String[] args) throws FileNotFoundException {
		
		int input = 0;
		int flag = 0;
		int CNT = 0; //counter for the number of teams that have been entered
		boolean loop = true;
		String enter = "";
		String strvar = "";
		int i = 0;
		int start = 0;
		int pastend = 0;
		
		//String enter = var.length();
		//int = var.charAt(index);
		//var.lastIndexOf("");
		//String = var.lastIndexOf("");
		//var.substring(start,pastend);
		
		String [] d = new String [6];


		do
		{
			cls();
			System.out.println("Character/String Menu Program");
			System.out.println("by Nnamdi Onyemelukwe");
			System.out.println(" ");
			System.out.println("Enter one of the following commands");
			System.out.println("1 -> Enter a String");
			System.out.println("2 -> Determine Character at an Index (var.charAt(index))");
			System.out.println("3 ->  Determine Index of a Character (var.indexOf(‘....’))");
			System.out.println("4 -> Determine Last Index of a Character (var.lastIndexOf(‘....’))");
			System.out.println("5 -> Print a Section of a String (var.substring(start,pastend))");
			System.out.println("6 -> Print All Characters in Upper Case (var.toUpperCase())");
			System.out.println("7 -> Quit");
			System.out.println(" ");
			
			System.out.print("Enter your option: ");
			enter = in.nextLine();
			try {									// for making sure users dont break programs
				input = Integer.parseInt(enter);
				
			}
			catch(Exception err)
			{
				input = 8;
			}
			
			switch (input)
			{
			
				case 1:
					flag = 0; 				// flag reset
					do
					{
						cls();
						System.out.println(" Enter a String");
						System.out.println(" By: Nnamdi Onyemelukwe");
						System.out.println();
						System.out.println("Enter the string you would like to use or a '/' for the menu (this will keep the original string.");
				        enter = in.nextLine();
				        if (enter.equals("/"))
				        {
				        break;
				        }
				        strvar = enter;
				        break;
						
						
					}while(flag != 1);             // end do loop for CASE 1
					break;
					
							
				case 2:
					do
					{
						cls();
						System.out.println("Determine Character at an Index");
						System.out.println("By Nnamdi Onyemelukwe ");
						System.out.println();
						System.out.println("Enter the integer value of the character you would like to see or '/' for the menu");
				        System.out.println("strvar = " + strvar);
				        System.out.println("strvar has a length of " + strvar.length());
				        enter = in.nextLine();
				        if (enter.equals("/"))
				        {
				        break;
				        }
				        try {									// for making sure users dont break programs
				        	input = Integer.parseInt(enter);
					        System.out.println("The character at index " + input + " is " + strvar.charAt(input));
							
						}
						catch(Exception err)
						{
							System.out.println("Invalid entry, please press enter for the menu");
					        enter = in.nextLine();
							input = 8;
						}
				        
				        System.out.println("Press enter for the menu");
				        enter = in.nextLine();
				        break;
						
						
					} while (flag != 2);
				break;					
					
				case 3:
					flag = 0;
					while (flag == 0) 
					{	
						cls();
						System.out.println("Determine Index of a Character");
						System.out.println(" By Nnamdi Onyemelukwe ");
						System.out.println(" ");
						System.out.println();
				        System.out.println("Enter the character that you would like to find the index value for or '/' for the menu");
				        System.out.println("strvar = " + strvar);
				        System.out.println("strvar has a length of " + strvar.length());
				        enter = in.nextLine();
				        if (enter.equals("/"))
				        {
				        break;
				        }
				        System.out.println("The index for character " + enter + " is " + strvar.indexOf(enter));
				        System.out.println("Press enter for the menu");
				        if (strvar.indexOf(enter)<0)
				        {
				        System.out.println("This indicates that no such letter is in the variable");
				        }
				        enter = in.nextLine();
				        break;
						
					}
					break;
						
				
				case 4:
					cls();
					System.out.println(" Determine Last Index of a Character  ");
					System.out.println(" By Nnamdi Onyemelukwe");
					System.out.print(" This will display each of the teams with the wins, losses, and percentage for each team. ");
					System.out.println();
					System.out.println();
			        System.out.println("Enter the character that you would like to find the last index value for or '/' for the menu");
			        System.out.println("strvar = " + strvar);
			        System.out.println("strvar has a length of " + strvar.length());
			        enter = in.nextLine();
			        if (enter.equals("/"))
			        {
			        break;
			        }
			        
			        try {									// for making sure users dont break programs
			        	input = Integer.parseInt(enter);
			        	System.out.println("The last index for character " + enter + " is " + strvar.lastIndexOf(enter));
			        	
						
					}
					catch(Exception err)
					{
						System.out.println("Invalid entry, please press enter for the menu");
				        enter = in.nextLine();
						input = 8;
					}
			        if (strvar.indexOf(enter)<0)
			        {
			        System.out.println("This indicates that no such letter is in the variable");
			        }
			        enter = in.nextLine();
			        break;
					
				case 5:
					cls();
					System.out.println("Print a Section of a String ");
					System.out.println("by Nnamdi Onyemelukwe");
					System.out.println(" ");
					 System.out.println("Enter the integer value of the character where you would like to start or '/' for the menu");
				        System.out.println("strvar = " + strvar);
				        System.out.println("strvar has a length of " + strvar.length());
				        enter = in.nextLine();
				        if (enter.equals("/"))
				        {
				        flag = 1;
				        break;
				        }
				        try {									// for making sure users dont break programs
				        	start = Integer.parseInt(enter);
					        System.out.println();
					        System.out.println("Enter the integer value for the index of the character pastend or '/' for the menu");
					        System.out.println("strvar = " + strvar);
					        System.out.println("strvar has a length of " + strvar.length());
					        enter = in.nextLine();
							
						}
						catch(Exception err)
						{
							System.out.println("Invalid entry, please press enter for the menu");
					        enter = in.nextLine();
							input = 8;
						}
			
				        if (enter.equals("/"))
				        {
				        break;
				        }
				 
				       try {
				    	   pastend = Integer.parseInt(enter);
					        System.out.println("strvar = " + strvar);
					        System.out.println("The substring for strvar.substring(" + start +", " + pastend + ") is " + strvar.substring(start, pastend));
				    	   
				       }
				       catch(Exception err)
				       {
				    	   System.out.println("Invalid entry, please press enter for the menu");
					        enter = in.nextLine();
							input = 8;
				    	   
				       }
				       System.out.println("Press enter for the menu");
				        enter = in.nextLine();
				       break;
					
					
					
					
				
				case 6:
					cls();
					System.out.println("Print All Characters in Upper Case ");
					System.out.println(" ");
					 System.out.println("By: Nnamdi Onyemelukwe");
				        System.out.println();
				        try {
				        	System.out.println("strvar = " + strvar);
					        System.out.println("strvar has a length of " + strvar.length());
					        System.out.println("In all caps it would be: " + strvar.toUpperCase());
					        enter = in.nextLine();
				        }
				        catch(Exception err)
				        {
				        	System.out.println("Invalid entry, please press enter for the menu");
					        enter = in.nextLine();
							input = 8;
				        }
				        break;
				
				case 7:
					System.out.println("Thank you for using this program");
				default:
					System.out.println(" Press enter to continue.");
					enter = in.nextLine();
			}
			
		}while (input != 7);
		in.close(); }  
		
		
		public static void cls() 
		{
			for (int i=1; i<=50; i++)
			{
				System.out.println();
			}
}
	
}

		