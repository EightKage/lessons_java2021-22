package lesson;
import java.util.Scanner;


public class PaintCalc {

	public static void main(String[] args) {
		Scanner scnr=new Scanner(System.in);
	       double wallHeight;
	       double wallWidth;
	       double wallLength;
	       double wallArea;
	       
	       
	       System.out.println("By: Nnamdi Onyemelukwe ");
	       System.out.println(" Paint Calculator ");
	       
	       System.out.println("Enter wall height(feet):");
	       wallHeight=scnr.nextDouble();
	       System.out.println("Enter wall lenght(feet):");
	       wallLength=scnr.nextDouble();
	       System.out.println("Enter wall width(feet):");
	       wallWidth=scnr.nextDouble();
	       wallArea=2*wallLength*wallHeight+2*wallWidth*wallHeight;
	       System.out.println("Wall Area:"+wallArea+" square feet");

	       double gallons=wallArea/400.0;
	       System.out.println("Paint needed:"+gallons+" gallons");
	       System.out.println("Cans needed:"+Math.round(gallons)+" can(s)");
	   }
	
		
		
		

	}


