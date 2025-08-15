package lesson;

import java.util.Scanner;

public class ReportCard {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		int TA =0; // total addition 
		int CA = 0;  // correct addition 
		int TS = 0;  // total sub
		int CS = 0;   // correct sub
		int TM = 0;   // total mutliple
		int CM = 0;   // correct mutiple 
		int TD = 0;   // total divison 
		int CD = 0;   // correct division 
		int p = 0;   // percent calc
		int x = 12;    // first random
		int y = 0;    // second random number 
		int a = 0;   // correct answer
		int i = 0;   // loop variable
		int input = 0; // numeric info
		String enter = "";  // string info
		
		do 
		{
			for(i=0;i<50;i++) {
				System.out.println("");
				
			}
			cls();
			System.out.println(" Report Card program ");
			System.out.println(" By Nnamdi Onyemelukwe");
			System.out.print(" This program will allow you too see what grade you will get on your report card: ");
			System.out.println("Enter one of the following commands:");
			System.out.println();
			System.out.printf("%20s %20s %20s %20s","Subject","Correct","Total","Percent");
			if(TA != 0) {
			p = percent(CA,TA);
			System.out.printf("\n%20s %20d %20d %20.0f","Addition",CA,TA,p);
			}
			else 
			{
			System.out.printf("\n%20s %20d %20d %20s","Addition",CA,TA,"N/A");
			}
			if(TS != 0) {
				p = percent(CS,TS);
				System.out.printf("\n%20s %20d %20d %20.0f","Subtraction",CS,TS,p);
				}
				else 
				{
				System.out.printf("\n%20s %20d %20d %20s","Subtraction",CS,TS,"N/A");
				}
			if(TM != 0) {
				p = percent(CM,TM);
				System.out.printf("\n%20s %20d %20d %20.0f","Multiplication",CM,TM,p);
				}
				else 
				{
				System.out.printf("\n%20s %20d %20d %20s","Multiplication",CM,TM,"N/A");
				}
			if(TM != 0) {
				p = percent(CD,TD);
				System.out.printf("\n%20s %20d %20d %20.0f","Division",CD,TD,p);
				}
				else 
				{
				System.out.printf("\n%20s %20d %20d %20s","Division",CD,TD,"N/A");
				}
			
			
			System.out.println();
			System.out.println();
			System.out.println("Press Enter to continue");
			enter = scnr.nextLine();
			break;
		
		
					
		}while(input != 3);
		scnr.close();
			


	}

	public static int percent(int cS, int tS) {
		return 0;
	}
	private static void cls() {
		for(int i = 1; i <= 50; i=i+1)
		{
			System.out.println();
		}
		
}	

}
