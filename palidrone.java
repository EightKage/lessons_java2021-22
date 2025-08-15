package lesson;

import java.util.Scanner;

public class palidrone {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		  String middle="";
		  String strvar = "";
		  int mid = 0;
		  int enter = 0;
	 
	        // Pointers pointing to the beginning
	        // and the end of the string
	        int i = 0, j = strvar.length() - 1;
	 
	        // While there are characters to compare
	        while (i < j) {
	 
	            // If there is a mismatch
	            if (strvar.charAt(i) != strvar.charAt(j))
	                return;
	 
	            // Increment first pointer and
	            // decrement the other
	            i++;
	            j--;
	        }
	 
	        // Given string is a palindrome
	        return;
	    }
	 
	    // Method 2
	    // main driver method
	    public static void main1(String[] args)
	    {
	        // Input string
	        String str = "geeks";
	 
	        //Convert the string to lowercase
	        str = str.toLowerCase();
	        // passing bool function till holding true
	        if (isPalindrome(str))
	 
	            // It is a palindrome
	            System.out.print("Yes");
	        else
	 
	            // Not a palindrome
	            System.out.print("No");
	    }

		private static boolean isPalindrome(String str) {
			// TODO Auto-generated method stub
			return false;
		}
	

	

}
