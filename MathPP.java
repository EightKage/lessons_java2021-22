package lesson;

import java.util.Scanner;

public class MathPP {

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
		int y = 12;    // second random number 
		int a = 0;   // correct answer
		int i = 0;   // loop variable
		int input = 0; // numeric info
		String enter = "";  // string info
		boolean loop = true;		
		
		do {
			for(i=0;i<50;i++) {
				System.out.println("");

			}//. for
			System.out.println(" Menu ");
			System.out.println(" By Nnamdi Onyemelukwe");
			System.out.print("");
			System.out.println("Enter one of the following commands:");
			System.out.println("1 - Add");
			System.out.println("2 - Subtraction");
			System.out.println("3 - Mutliplication");
			System.out.println("4 - Division");
			System.out.println("5 - Report Card");
			System.out.println("6 - Quit");
			System.out.println("Enetr Your Option ");
			input = scnr.nextInt();
			scnr.nextLine();
			
			switch(input)
			{
			case 1:
				cls();
				System.out.println("Addition");
				do {
					x = (int) (Math.random()*12+1);
					y = (int) (Math.random()*12+1);
					System.out.println(" Addition Practice ");
					System.out.println(" By Nnamdi Onyemelukwe");
					System.out.println("The Addition "+x+" + "+y+" =" );
					System.out.println(" Enter Your answer: ");
					a = scnr.nextInt();
					scnr.nextLine();

					if(a != (x+y)) {
						System.out.print("This answer is incorrect ");

						
					}
					else {
						System.out.println(" Your Answer is correct: ");
						System.out.print("The Addition "+x+" + "+y+" ="+a );
				        System.out.println();
					}
					System.out.println("Press Enter to continue");
					enter = scnr.nextLine();
				}while(input != 1);
				System.out.println("Press Enter to continue");
				enter = scnr.nextLine();
				break;
			
			
			case 2:
				cls();
				loop = true;
				System.out.println("Subtraction");
				do {
					x = (int) (Math.random()*12+1);
					y = (int) (Math.random()*12+1);
					if(x<y){
						i = x;
						x = y;
						y = i;
						
					}
					System.out.println(" Subtraction Practice ");
					System.out.println(" By Nnamdi Onyemelukwe");
					System.out.println("The Subtraction "+x+" - "+y+" =" );
					System.out.println(" Enter Your answer: ");
					a = scnr.nextInt();
					scnr.nextLine();
					
					TS=TS+1;

					if(a != (x-y)) {
						System.out.print("This answer is incorrect ");
						System.out.println(" The correct answer is: " + (x-y));
						System.out.print("The Subtraction "+x+" - "+y+" ="+(x-y) );
				        System.out.println();

						
					}
					else {
						System.out.println(" Your Answer is correct: ");
						System.out.print("The Subtraction "+x+" - "+y+" ="+a );
				        CS = CS + 1;
						System.out.println();
					}
					System.out.println("Press Enter to continue or a '/' for menu");
					enter = scnr.nextLine();
					if(enter.contentEquals("/")) {
						loop = false;
					}
				}while(loop);
				break;
				
				
			case 3:
				cls();
				loop = true;
				System.out.println("Mutiplication");
				do {
					x = (int) (Math.random()*12+1);
					y = (int) (Math.random()*12+1);
					if(x<y){
						i = x;
						x = y;
						y = i;
						
					}
					System.out.println(" Mutiplication Practice ");
					System.out.println(" By Nnamdi Onyemelukwe");
					System.out.println("The Mutiplication "+x+" * "+y+" =" );
					System.out.println(" Enter Your answer: ");
					a = scnr.nextInt();
					scnr.nextLine();
					
					TM=TM+1;

					if(a != (x*y)) {
						System.out.print("This answer is incorrect ");
						System.out.println(" The correct answer is: " + (x*y));
						System.out.print("The Mutiplication "+x+" * "+y+" ="+(x*y) );
				        System.out.println();

						
					}
					else {
						System.out.println(" Your Answer is correct: ");
						System.out.print("The Mutiplication "+x+" * "+y+" ="+a );
				        CM = CM + 1;
						System.out.println();
					}
					System.out.println("Press Enter to continue or a '/' for menu");
					enter = scnr.nextLine();
					if(enter.contentEquals("/")) {
						loop = false;
					}
				}while(loop);
				break;
			
			case 4:
				cls();
				loop = true;
				System.out.println("Division");
				do {
					x = a*y;
					y = (int) (Math.random()*10+1);
					a = (int)(Math.random()*10);
					
					
					System.out.println(" Division Practice ");
					System.out.println(" By Nnamdi Onyemelukwe");
					System.out.println("The Division "+x+" / "+y+" =" );
					System.out.println(" Enter Your answer: ");
					a = scnr.nextInt();
					scnr.nextLine();
					
					TD=TD+1;

					if(a != (x/y)) {
						System.out.print("This answer is incorrect ");
						System.out.println(" The correct answer is: " + (x/y));
						System.out.print("The Division "+x+" / "+y+" ="+(x/y) );
				        System.out.println();

						
					}
					else {
						System.out.println(" Your Answer is correct: ");
						System.out.print("The Division "+x+" / "+y+" ="+a );
				        CD = CD + 1;
						System.out.println();
					}
					System.out.println("Press Enter to continue or a '/' for menu");
					enter = scnr.nextLine();
					if(enter.contentEquals("/")) {
						loop = false;
					}
				}while(loop);
				break;
				
			
			case 5:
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
				break;
			case 6:
				cls();
				System.out.println("Quit");
				System.out.println("Press Enter to continue");
				enter = scnr.nextLine();
				break;
			default:
				System.out.println("Done.");
				break;
			}//  switch
		}while(input != 3);
	

		}
		public static int percent(int CD, int TD) {
		return 0;
		
	}
		private static void cls() {
			for(int i = 1; i <= 50; i=i+1)
			{	
				System.out.println();
			}

}
}
