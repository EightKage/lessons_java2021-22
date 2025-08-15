package lesson;
import java.io.File;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.Scanner;

public class OuizPP {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		String [] q = new String [101];
		String [] ca = new String [101];
		String [] a1 = new String [101];
		String [] a2 = new String [101];
		String [] a3 = new String [101];
		String [] d = new String [6];
		int [] p =new int [5];
		int input = 0;
		int flag = 0;
		int CNT = 0;
		int I = 0;
		int TQ = 0; 
		int CQ = 0;
		int j = 0;
		int x = 0;
		int y = 0;
		int flagp = 0;
		
		
		
		do {
			cls();
			System.out.println("Quiz Generating Program");
			System.out.println("by Nnamdi Onyemelukwe");
			System.out.println(" ");
			x = (int) (Math.random()* CNT + 1);
			System.out.println("x ="+x);
			System.out.println("cnt =" +CNT);
			d[0]=q[x];
			d[1]=ca[x];
			d[2]=a1[x];
			d[3]=a2[x];
			d[4]=a3[x];
			for(I =1; I<=4;I=I+1) {
				p[I]=0;
				
			}
			y = (int) (Math.random()* 4 + 1);
			flagp = 0;
			break;
			
			
			
			
			
		}while(flag != 1);
			
		

	}

	private static void cls() {
		
	}

}
