package lesson;
import java.util.Scanner;


public class Encryption {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner nnamdi = new Scanner(System.in);
		//ints
		int a= 0; //ASCII value
		int c= 0; //cypher
		int i= 0; //loop variable
		int l= 0; //length
		int cnt= 0; //count
		int in= 0; //switch\
		//strings
		String enter= "";
		String input= "";
		String output= "";
		//characters
		char x= ' ';
		//boolean
		boolean loop= true;
		do
		{
			cls();
			//title credits
			System.out.println("Encryption Program");
			System.out.println("By: Nnamdi Onyemelukwe");
			System.out.println();
			//main menu
			System.out.println("Welcome to the Main Menu");
			System.out.println();
			System.out.println("1-> Enter Encryption Cypher");
			System.out.println("2-> Encrypt a Message");
			System.out.println("3-> De-encrypt a Message");
			System.out.println("4-> Quit");
			System.out.println();
			System.out.print("Enter your option (1-4): ");
			enter= nnamdi.nextLine();
			try
			{
				in= Integer.parseInt(enter);
			}
			catch (Exception err)
			{
				in= 5;
			}
			switch (in)
			{
			case 1: 
				//Enter Encryption Cypher
				loop= true;
				do
				{
					cls();
					System.out.println("Enter Encryption Cypher");
					System.out.println("By: Nnamdi Onyemelukwe");
					System.out.println();
					System.out.println("In this section you will be able to determine what number you want to use for your cypher");
					System.out.println("This number must be a value between 1 and 18");
					System.out.println();
					System.out.print("Please enter your number here: ");
					enter= nnamdi.nextLine();
					try
					{
						c= Integer.parseInt(enter);
					}
					catch(Exception err)
					{
						System.out.println();
						System.out.println("Invalid Input! Press enter for the Main Menu");
						enter= nnamdi.nextLine();
						break;
					}
					if (c<1||c>18)
					{
						System.out.println();
						System.out.println("Invalid Input! You must select a value between 1 and 18. Press enter for the Main Menu");
						enter= nnamdi.nextLine();
						break;
					}
					System.out.println();
					System.out.println("Your value: "+c);
					System.out.println();
					System.out.print("Press enter to choose a new cypher value, or hit '/' for the main menu: ");
					cnt= 1; //count now is one since you have added a cypher 
					enter= nnamdi.nextLine();
					if (enter.equals("/"))
					{
						loop= false;
						break;
					}
				}while(loop=true);
				break;
			case 2:
				//Encrypt a Message
				loop= true;
				do
				{
					cls();
					System.out.println("Encrypt a Message");
					System.out.println("By:Nnamdi Onyemelukwe");
					System.out.println();
					System.out.println("In this section you will be able to encrypt a message using your cypher value");
					System.out.println();
					if (cnt==0)
					{
						System.out.println("You have not entered a cypher value. Please complete this in option 1");
						System.out.println();
						System.out.println("Press enter for the main menu");
						enter= nnamdi.nextLine();
						break;
					}
					System.out.print("Please enter a line of text here, or hit '/' for the main menu: ");
					input= nnamdi.nextLine();
					if (input.equals("/"))
					{
						break;
					}
					System.out.println();
					System.out.println("Your orginal message is: "+input);
					System.out.println();
					l= input.length();
					for(i=0;i<l;i++)
					{
						a= (int)input.charAt(i)-c;
						x= (char)a;
						output= output+x;
					}
					System.out.println("Your encrypted message is: "+output);
					System.out.println();
					System.out.print("Press enter to write a new message, or hit '/' for the main menu: ");
					enter= nnamdi.nextLine();
					if (enter.equals("/"))
					{
						loop= false;
						break;
					}
				}while(loop=true);
				break;
			case 3:
				//De-encrypt a Message
				loop= true;
				do
				{
					cls();
					System.out.println("De-encrypt a Message");
					System.out.println("By:Nnamdi Onyemelukwe");
					System.out.println();
					System.out.println("In this section you will be able to de-encrypt a message using your cypher value");
					System.out.println();
					if (cnt==0)
					{
						System.out.println("You have not entered a cypher value. Please complete this in option 1");
						System.out.println();
						System.out.println("Press enter for the main menu");
						enter= nnamdi.nextLine();
						break;
					}
					System.out.print("Please enter your encrypted message here, or hit '/' for the main menu: ");
					output= nnamdi.nextLine();
					if (output.equals("/"))
					{
						break;
					}
					System.out.println();
					System.out.println("Your original message is: "+output);
					l= output.length();
					for(i=0;i<l;i++)
					{
						a= (int)output.charAt(i)+c;
						x= (char)a;
					}
					System.out.println();
					System.out.println("Your de-encrypted message is: "+input);
					System.out.println();
					System.out.print("Press enter to re-enter your numbers, or hit '/' for the main menu: ");
					enter= nnamdi.nextLine();
					if (enter.equals("/"))
					{
						loop= false;
						break;
					}
					System.out.println("Press enter for the main menu");
					enter= nnamdi.nextLine();
					break;
				}while(loop=true);
				break;
			case 4:
				//Quit
				cls();
				System.out.println("Thank you for using my program! Have a nice day!");
				break;
			default:
				cls();
				System.out.println("ERROR! Your choice must be a value between 1 and 4");
				System.out.println();
				System.out.println("Press enter to continue");
				enter= nnamdi.nextLine();
				break;
			}
		}while (in!=4);
		nnamdi.close();
	}
	public static void cls()
	{
		for(int i=1;i<50;i=i+1)
		{
			System.out.println();
		}
	}
}

