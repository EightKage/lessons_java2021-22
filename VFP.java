package lesson;

import java.util.Scanner;

public class VFP {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);

		double l = 0;
		double w = 0;
		double h = 0;
		int i = 0;
		double vol = 0;
		double area = 0;
		double per = 0;
		int flag = 0;
		
		do {
			for(i=0;i<50;i++) {
				System.out.println("");
			}
				System.out.println(" Menu ");
				System.out.println(" By Nnamdi Onyemelukwe");
				System.out.print("This is a program that will ask for the length,width, and heigh, then i will display the volume floor area and perimiter");
				System.out.println();
				System.out.println("Please enter the lenght of the room: ");
				l = scnr.nextDouble();
				scnr.nextLine();
				if(l < 0) 
				{
					flag = 1;
					break;
				}
				System.out.print("Please enter the width of the room: ");
				w = scnr.nextDouble();
				scnr.nextLine();
				if(w < 0) 
				{
					flag = 1;
					break;
				}
				System.out.print("Please enetr the height of the room: ");
				h = scnr.nextDouble();
				scnr.hasNextLine();
				if(h < 0) 
				{
					flag = 1;
					break;
				}
				cls();
				System.out.println("Volume, Floor/Area, and Perimiter");
				System.out.println("By Nnamdi");
				System.out.println();
				System.out.println("The results");
				System.out.println("Length: " +l);
				System.out.println("Width: " +w);
				System.out.println("Height " +h);
				System.out.println();
				System.out.printf("%20s","Volume");
				System.out.printf("%20s", "Floor Area");
				System.out.printf("%20s\n","Perimiter");
				vol = volume(l*w*h);
				System.out.printf("%20.2f", +vol);
				System.out.printf("%12s","Cubic Units");
				area = floorArea(2*l+2*w);
				System.out.printf("%20.2f", +area);
				System.out.printf("%10s","Sq Units");
				per=perimeter(l*w);
				System.out.printf("%20.2f", +per);
				System.out.printf("%10s"," Units");
				
				
				 

				
			
		}while(flag != 1);

	}
	
	private static double floorArea(double d) {
		return (2*l+2*w);
	}

	private static double perimeter(double d) {
		return (l*w);
	}

	private static double volume(double d) {
		return (l*w*h);
	}
	

	public static void cls() {
		
		for(int i = 1; i <= 50; i=i+1)
		{	
			System.out.println();
		}
}
}
