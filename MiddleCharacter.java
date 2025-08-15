package lesson;

import java.util.Scanner;

public class MiddleCharacter {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		  String middle="";
		  String strvar = "";
		  int mid = 0;
		  int enter = 0;
		 
		      System.out.println("Print Middle Character");
		      System.out.println("By Nnamdi Onyemelukwe");
		      System.out.println();
		      System.out.println("Enter a string:");
		      strvar = in.nextLine();
		      System.out.println();
		      System.out.println();
		      System.out.println("strvar = " + strvar);
		      System.out.println("strvar has a length of " + strvar.length());
		      if(strvar.length()==0) {
		       System.out.println("No middle for a string of length 0.");
		       System.out.println("Enter to continue");
		       strvar = in.nextLine();
		       enter =1;  
		      }
		      if ( enter !=1) {
		      mid=(strvar.length())/2;
		      if(strvar.length()%2==1) {
		      middle=middle+strvar.charAt(mid);
		      System.out.println("Since "+strvar+" has an odd number of characters there is only 1 middle character.");
		      System.out.println("Middle character: "+middle);
		      }else {
		       middle=middle+strvar.charAt(mid-1);
		       middle=middle+strvar.charAt(mid);
		       System.out.println("Since "+strvar+" has an even number of characters there are 2 middle characters.");
		      System.out.println("Middle characters: "+middle);
		      }

		}
		}
		}

