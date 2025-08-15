package lesson;
import java.util.Scanner;

public class Notes {

	public static void main(String[] args) {
		int input = 0;
		String enter = "";
		int i = 0;
		Scanner in = new Scanner(System.in);
		do {
			
			
			for(i=0;i<50;i++) {
				System.out.println("");

			}
			
			
			
			System.out.println("Enter one of the following commands:");
			System.out.println("1 - something..");
			System.out.println("2 - something else.. ");
			System.out.println("3 - exit");
			System.out.println("Enetr Your Option ");
			input = in.nextInt();
			in.nextLine();
			
			switch(input) 
			{
			case 1:
				cls();
				System.out.println("THis is what happens whenm 1 is pressed");
				System.out.println("Press Enetr to continue");
				enter = in.nextLine();
				break;
				
			
			case 2:
				cls();
				System.out.println("THis is what happens whenm 2 is pressed");
				System.out.println("Press Enetr to continue");
				enter = in.nextLine();
				break;
			
			case 3:
				cls();
				System.out.println("This is what happened when 3 is pressed ");
				
			default:
				System.out.println("Done.");
				break;

		}

	}while(input != 3);
	
	}
	private static void cls() {
		for(int i = 1; i <= 50; i=i+1)
		{
			System.out.println();
		}
		
}
}
	
	
