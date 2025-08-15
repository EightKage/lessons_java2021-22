package lesson;
import java.util.Scanner;


public class CodeDecode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub//scanner
		Scanner inn = new Scanner(System.in);
		//ints
		int a= 0; //2nd option
		int c= 0; //for the ASCII value
		int i= 0; //loop variable
		int l= 0; //length
		int y= 0; //start
		int z= 0; //end
		int in= 0; //input
		//characters
		char x= ' ';
		//strings
		String cap= "";
		String enter= ""; 
		String input= "";
		String output= "";
		//boolean
		boolean loop= true;
		//methods
		cls(); //clearing the screen
		do
		{
			cls();
			//title credits
			System.out.println("Hexnare Code/Decode Program");
			System.out.println("By:Nnamdi Onyemelukwe");
			System.out.println();
			//main menu
			System.out.println("Welcome to the Main Menu");
			System.out.println();
			System.out.println("1-> Code a Message");
			System.out.println("2-> Decode a Message");
			System.out.println("3-> Quit");
			System.out.println();
			System.out.print("Enter your option (1-3): ");
			enter= inn.nextLine();
			try
			{
				in= Integer.parseInt(enter);
			}
			catch (Exception err)
			{
				in= 4;
			}
			switch (in)
			{
			case 1: 
				//code
				loop=true;
				do
				{
					cls();
					//title credits
					System.out.println("Code a Message");
					System.out.println("By:Nnamdi Onyemelukwe");
					System.out.println();
					System.out.println("In this section you will be able to send a message");
					System.out.println();
					System.out.print("Please enter a line of text here, or hit '/' for the main menu: ");
					try
					{
						input= inn.nextLine();
					}
					catch (Exception err)
					{
						System.out.println("Invalid Input! Try again!");
						System.out.println();
						System.out.println("Press enter for the Main Menu");
						enter= inn.nextLine();
						break;
					}
					if (input.equals("/"))
					{
						break;
					}
					l= input.length();
					cap= input.toUpperCase();
					System.out.println();
					System.out.println("Your text: "+cap);
					System.out.println();
					System.out.print("Your coded message is ");
					for (i=0;i<l;i++)
					{
						c= Integer.valueOf(cap.charAt(i));
						if (c<65||c>90) //less than 65 and greater than 90 means it is not a capital letter
						{
							System.out.print(" "); //I will print a space if either of these are true
						}
						else
						{
							System.out.print(c);
						}
					}
					System.out.println();
					System.out.println();
					System.out.print("Press enter to re-enter a line of text, or hit '/' for the main menu: ");
					enter= inn.nextLine();
					if (enter.equals("/"))
					{
						loop= false;
						break;
					}
				}while (loop=true);
				break;
			case 2:
				//decode
				loop=true;
				do
				{
					cls();
					//title credits
					System.out.println("Decode a Message");
					System.out.println("By:Nnamdi Onyemelukwe");
					System.out.println();
					System.out.println("In this section you will be able to decode a secret message");
					System.out.println();
					System.out.print("Please enter your numbers here, or hit '/' for the main menu: ");
					try
					{
						output= inn.nextLine(); //the numbers will be entered as a string
					}
					catch (Exception err)
					{
						System.out.println();
						System.out.println("Invalid Input! Try again!");
						System.out.println();
						System.out.println("Press enter for the Main Menu");
						enter= inn.nextLine();
						break;
					}
					if (output.equals("/"))
					{
						break;
					}
					l= output.length();
					System.out.println();
					System.out.println("Your numbers: "+output);
					System.out.println();
					System.out.print("Your decoded message is ");
					for (i=0;i<l;i=i+2)
					{
						if (output.substring(i,i+1).equals(" ")) //this will detect a space in the numbers
						{
							System.out.print(" "); //it will then print out a space
							i--; //the count will decrease and then count by 2 again if there is a space
						}
						else 
						{
							c= Integer.valueOf(output.substring(i,i+2));
							x= (char)c;
							System.out.print(x);
						}
					}
					System.out.println();
					System.out.println();
					System.out.print("Press enter to re-enter your numbers, or hit '/' for the main menu: ");
					enter= inn.nextLine();
					if (enter.equals("/"))
					{
						loop= false;
						break;
					}
				}while (loop=true);
				break;
			case 3:
				//Quit
				cls();
				System.out.println("Thank you for using my program! Have a nice day!");
				break;
			default:
				cls();
				System.out.println("ERROR! Your choice must be a value between 1 and 3");
				System.out.println();
				System.out.println("Press enter to continue");
				enter= inn.nextLine();
				break;
			}
	}
	while (in != 3);
	inn.close();
	}
	public static void cls()
	{
		for(int i=1;i<50;i=i+1)
        {
            System.out.println();
        }
	}

}

