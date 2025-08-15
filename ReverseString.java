package lesson;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		String enter = "";
		String OG = "";
		String Rev = "";
        String res="";

		System.out.println("");
		System.out.println("By:Nnamdi Onyemelukwe");
		System.out.println();
		System.out.println("Enter a String to put in reverse ");
		OG = in.nextLine();
		
		int length = OG.length();
		
		for(int i = length - 1; i >= 0; i--) {
			Rev = Rev + OG.charAt(i);
			
		}
		System.out.println("Reverse of the string entered: " +Rev);
		Rev = "";
		for(int i = length - 1; i >= 0; i--) {
			Rev = Rev + OG.substring(i,i+1);
			
		}
		System.out.println("Reverse of the string entered: " +Rev);
		if( Rev.length() == OG.length()) {
			OG=OG.replaceAll(" ","").toUpperCase();
            for(int i = OG.length()-1;i>=0;i--)
                res = res+OG.charAt(i);
            if(OG.equals(res)) {
                System.out.println("Yes");
                System.out.println("Capitilization of the string entered: " +OG);
    			System.out.println("This is a Palidrome");

            }else {
                System.out.println("No: "+res);
                System.out.println("Capitilization of the string entered: " +OG);
                System.out.println("This is not a Palidrome");
            }
		}
		
		

	}

}
