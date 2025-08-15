package lesson;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class FinalReview {

	public static void main(String[] args) {
		int input = 0;
		String enter = "";
		char x = ' ';
		double n = 0;
		int r = 0;
		int i = 0;
		int j = 0;
		int cnt = 0;
		int len = 0;
		int flag =0;
		int nflag = 0;
		char [][] alpha = new char [27][3];
		String encode = "";
		String decode = "";
		for(i = 1;i<=26;i=i+1)
		{
			alpha[i][1] = (char) (i+64);
			System.out.println(alpha[i][1]);
		}
		Scanner in = new Scanner(System.in);
		do {
			cls();
			System.out.println("CS 122 Final Review");
			System.out.println("by");
			System.out.println("Nnamdi Onyemelukwe");
			System.out.println();
			System.out.println("1 - Enter Key");
			System.out.println("2 - Enter a Message to Code");
			System.out.println("3 - Enter a Message to Decode");
			System.out.println("4 - exit");
			System.out.println();
			System.out.print("Enter Your Option ");
			enter = in.nextLine();
			if (enter.equals(""))
			{ enter = "5"; }
			try
			{
				input = Integer.parseInt(enter);
			}
			catch (Exception err)
			{
				input = 5;
			}

		    switch (input)
		    {
		        case 1:
		        cls();
				System.out.println("Enter Key");
				System.out.println("by");
				System.out.println("Nnamdi Onyemelukwe");
				System.out.println();
				System.out.println("Press Enter to generate the new Key Alphabet, or a / to keep the old one");
				enter = in.nextLine();
				if (enter.equals("/"))
				{
					enter = "";
					break;
				}
				enter = enter.toUpperCase();
				System.out.println("The original Key was " + enter);
				
				for (i =enter.length()-1;i>0;i--) {
				if (enter.charAt(i)<65 || enter.charAt(i)>90) {
				enter = enter.substring(0 , i) +""+ enter.substring( i+1, enter.length());
				continue;
				}
				
				nflag=0;
				for (j=0;j<enter.length();j++) {
				if (enter.charAt(i) == (enter.charAt(j))) {
				nflag++;
				}
				
				
				}
				
				if (nflag>1) {
				enter=enter.substring(0 , i)+"" + enter.substring( i+1 , enter.length());
				continue;
				}

				}
				for (i=0;i<enter.length();i++) {
				alpha[i+1][2] = enter.charAt(i);
				cnt++;
				}
				
				
				cnt = 0;
				do {
					n = Math.random();
					r = (int) (n*26 + 65);
					x = (char) (r);
					
					flag = 0;
					for (i=1;i<=cnt;i=i+1)
					{
						if (x == alpha[i][2]) {
							
							flag = 1;
						}
					}
					if (flag == 0) {
						cnt = cnt + 1;
						alpha[cnt][2] = x;
					}
				} while (cnt != 26);

				for(i = 1;i<=26;i=i+1)
				{
					System.out.println(alpha[i][1] + " ---> " + alpha[i][2] );
				}
				
				System.out.print("Press Enter");
				enter = in.nextLine();
				break;
				
		        case 2: 
		        cls();
				System.out.println("Enter a Message to Code");
				System.out.println("by");
				System.out.println("Nnamdi Onyemelukwe ");
				System.out.println();
				System.out.println("Enter the message to code, '/' to return to the menu ");
				enter = in.nextLine();
				if (enter.equals("/"))
				{
					enter = "";
					break;
				}
				enter = enter.toUpperCase();
				encode = "";
				len = enter.length();
				for (i=0;i<len;i=i+1)
				{
					flag = 0;
					for (j=1;j<=26;j=j+1)
					{
						x = enter.charAt(i);
						if(x == alpha[j][1])
						{
							encode = encode + alpha[j][2];
							flag = 1;
							break;
						}
					}
					if (flag == 0)
					{
						encode = encode + "*";
					}
				}
				System.out.println("The original message was " + enter);
				System.out.println("The encoded message is " + encode);
		        System.out.println("Press Enter to Continue");
		        enter = in.nextLine();
		        break;
		        
		        case 3: 
		        cls();
				System.out.println("Enter a Message to Decode");
				System.out.println("by: Nnamdi Onyemelukwe");
				System.out.println(" ");
				System.out.println();
				System.out.println("Enter the message to decode, '/' to return to the menu ");
				enter = in.nextLine();
				if (enter.equals("/"))
				{
					enter = "";
					break;
				}
				enter = enter.toUpperCase();
				decode = "";
				len = enter.length();
				for (i=0;i<len;i=i+1)
				{
					flag = 0;
					for (j=0;j<26;j=j+1)
					{
						x = enter.charAt(i);
						if(x == alpha[j][2])
						{
							decode = decode + alpha[j][1];
							flag = 1;
							break;
						}
					}
					if (flag == 0)
					{
						decode = decode + "*";
					}
				}
				System.out.println("The encoded message was " + enter);
				System.out.println("The decoded message is " + decode);
		        System.out.println("Press Enter to Continue");
		        enter = in.nextLine();
		        break;
		        
		        case 4: 
		            // .. exit program
		        	System.out.println("That's All Folks");
		            break;
		        default:
		            System.out.println("Choice must be a value between 1 and 4.");
		        	System.out.println("Press Enter to Continue");
		        	enter = in.nextLine();
		        	break;
		    }   
		} while (input != 4);
		in.close();
	}

	public static void cls() {
		for (int i=0;i<50;i++)
		{
			System.out.println();
		}	
	}

}
