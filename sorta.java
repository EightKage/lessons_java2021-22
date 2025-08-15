package lesson;

import java.util.Scanner;

public class sorta {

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
			a[i] = i+1;
			b[i]=a[i];
		}
		a[cnt]=1;
		b[cnt]=a[cnt];
		System.out.println("All Done Generating "+cnt+ " Numbers");
		System.out.println("Press enter to show the amount "); 
		enter = in.nextLine();
		System.out.println(" bubble sort");
	//  bubble search
		for(i=1; i<=20; i=i+1) {
			System.out.printf("%10d",a[i]);
			System.out.printf("%10d", a[i+20]);
			System.out.printf("%10d", a[i+40]);
			System.out.printf("%10d", a[i+60]);
			System.out.printf("%10d", a[i+80]);

		}
		System.out.println();
		System.out.print("Press enter to start the sort "); 
		in.nextLine();
		long start = System.currentTimeMillis();
		for(j=1; j<=cnt; j=j+1) {
		 
			
			
			
			for(i=1; i<=cnt-1; i=i+1) {
				if(a[i]>a[i+1]) {
					t=a[i];
					a[i]=a[i+1];
					a[i+1]=t;
					
				}
			}
		}
		long end = System.currentTimeMillis();
		long timeTaken = (end - start); //

		System.out.println("I have sorted "+cnt+ " items");
		System.out.println();
		System.out.println("Press enter to show the results "); 
		enter = in.nextLine();
		System.out.println("Time taken: " + timeTaken + " miliseconds!");
		// modified bubble 
		System.out.println(" Modified bubble sort");
		for(i=1; i<=cnt; i=i+1) {
			a[i]=b[i];
		}
		System.out.println("Press enter to start the sort ");
		enter = in.nextLine();
		
		// display the first 100 items
		for(i=1;i<=20;i=i+1) {
			a[i]=b[i];
		}
		System.out.println("Press enetr to show a sample of the unsorthed list");
		System.out.println("Press enter to display the sort ");
		enter = in.nextLine();
		
		for(i=1;i<=20;i=i+1) {
			
			System.out.printf("%10d",a[i]);
			System.out.printf("%10d", a[i+20]);
			System.out.printf("%10d", a[i+40]);
			System.out.printf("%10d", a[i+60]);
			System.out.printf("%10d", a[i+80]);
		}
		System.out.println("Press enter to start the sort ");
		enter = in.nextLine();
		j=cnt;
		long start1 = System.currentTimeMillis();
		do {
			flag=0;
			for(i=1;i<=j-1;i=i+1) {
				
				if(a[i]>a[i+1]) {
					t=a[i];
					a[i]=a[i+1];
					a[i+1]=t;
					flag=i;
				}
				
			}
			j=flag;
		}while(flag!=0);
		long end1 = System.currentTimeMillis();
		long timeTaken1 = (end1 - start1);
		System.out.println("I have sorted "+cnt+ " items");
		System.out.println();
		System.out.println("Press enter to show the results "); 
		enter = in.nextLine();
		System.out.println("Time taken: " + timeTaken1 + " miliseconds!");
		// reverse modified search
		System.out.println(" reverse modified search ");

		for(i=1;i<=cnt;i=i+1) {
			a[i]=b[i];
		}
		System.out.println("Press enter to show a sample of the unsorthed list");
		System.out.println("Press enter to start the sort ");
		enter = in.nextLine();
		
		for(i=1;i<=20;i=i+1) {
			
			System.out.printf("%10d",a[i]);
			System.out.printf("%10d", a[i+20]);
			System.out.printf("%10d", a[i+40]);
			System.out.printf("%10d", a[i+60]);
			System.out.printf("%10d", a[i+80]);
		}
		System.out.println("Press enter to start the sort ");
		enter = in.nextLine();
		
		j=1;
		long start2 = System.currentTimeMillis();
		do {
			
			flag=0;
			for(i=cnt-1;i>=j-1;i=i-1) {			
				if(a[i]>a[i+1]) {
					t=a[i];
					a[i]=a[i+1];
					a[i+1]=t;
					flag=i;
				}
				
			}
			j=flag;
		}while(flag!=0);
		long end2 = System.currentTimeMillis();
		long timeTaken2 = (end2 - start2);
		System.out.println("I have sorted "+cnt+ " items");
		System.out.println();
		System.out.println("Press enter to show the results "); 
		enter = in.nextLine();
		System.out.println("Time taken: " + timeTaken2 + " miliseconds!");
		
		// 

	}

}//find the a