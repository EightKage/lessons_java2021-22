package lesson;

import java.util.Scanner;

public class SortProgram {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int [] a = new int[100001];
		int [] b = new int[100001];
		int flag = 0;
		int i = 0;
		int j = 0;
		int t =0;
		int cnt = 100000;
		int x = 0;
		double n = 0.0;
		String enter = "";
		
		
		for(i=1; i<=cnt; i=i+1) {
			n = Math.random();
			a[i] = (int)(n*100000 + 1);
			b[i]=a[i];
		}
		System.out.println("All Done Generating "+cnt+ " Numbers");
		System.out.println("Press enter to show the amount "); 
		enter = in.nextLine();
		
		for(i=1; i<=20; i=i+1) {
			System.out.printf("%10d",a[i]);
			System.out.printf("%10d", a[i+20]);
			System.out.printf("%10d", a[i+40]);
			System.out.printf("%10d", a[i+60]);
			System.out.printf("%10d", a[i+80]);



		}
		System.out.println("Press enter to start the sort "); 
		enter = in.nextLine();
		for(j=i; j<=cnt; j=j+1) {
			for(i=1; i<=cnt-1; i=i+1) {
				if(a[i]>a[i+1]) {
					t=a[i];
					a[i]=a[i+1];
					a[i+1]=t;
					
				}
			}
		}
		System.out.println("I have sorted "+cnt+ " items");
		System.out.println("Press enter to show the results "); 
		enter = in.nextLine();



	}

}//find the avaerage do not forget 
