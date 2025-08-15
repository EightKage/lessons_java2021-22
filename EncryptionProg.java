package lesson;

import java.util.Scanner;

public class EncryptionProg {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int i = 0;
		String input = "";
		int start = 0;
		int end = 0;
		char x = ' ';
		System.out.println(" Enter at the staring value for the asc (hint 1): ");
		input=in.nextLine();
		start = Integer.parseInt(input);
		System.out.println(" Eneter athe ending value for the asc (hint 127): ");
		input=in.nextLine();
		end = Integer.parseInt(input);
		System.out.println(" Press enter to view the characters: ");
		input=in.nextLine();
		for(i=start;i<end;i++) {
			x = (char) i;
			System.out.println("The character is " +x+" the ASC value is " + x);
		}

	}

}
