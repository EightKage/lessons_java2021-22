package lesson;
import java.util.Scanner;

public class Simple_Login {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		
		double passcode =0;
		
		System.out.println(" Simple login: ");
        System.out.println("By: Nnamdi Onyemelukwe ");
        System.out.println("What is your passcode:");
        passcode = scnr.nextDouble();
        scnr.close();
        if (passcode == 8457) {
    		System.out.println(" Hello User:" );
        }
    		else {
    			System.out.println(" Error  ");

    		}

        	
        
        

	}

}
