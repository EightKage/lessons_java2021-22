package lesson;

import java.util.Scanner;

public class PalidroneQuiz {
	public static void main(String args[]){
	       Scanner in = new Scanner(System.in);
			String cap= "";
			String enter= ""; 
			String input= "";
			String output= "";
			String s = "";


	       System.out.println("Palidrome Check");
		      System.out.println("By Nnamdi Onyemelukwe");
		      System.out.println();
		      System.out.println("Enter a string:");
		      
		      s = in.nextLine();

	       checkPalindrome(s);
	       }
	   //method header here  
	       public static void checkPalindrome(String s){
	           //removing spaces
	               1s=s.replaceAll(" ","").toLowerCase();
	               String res="";
	               // reversing the string
	               for(int i = s.length()-1;i>=0;i--)
	                   res = res+s.charAt(i);
	               if(s.equals(res)) {
	                   System.out.println("Yes");
	       				System.out.println("This is a Palidrome");

	               }else {
	                   System.out.println("No: "+res);
	                   System.out.println("This is not a Palidrome");
	               }
	              
					
	               
	       //method body here

	       }
	}