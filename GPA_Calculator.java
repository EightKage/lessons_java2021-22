package lesson;
import java.util.Scanner;



public class GPA_Calculator {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
        double NW_credits = 0;
        double NW_gpa = 0;
        double W_credits =0;
        double W_gpa =0;
        double Overall_QP =0;
        double Overall_credits =0;
        double Overall_gpa = 0;
	     System.out.println(" GPA Calculator ");
        System.out.println("By: Nnamdi Onyemelukwe ");
        
        System.out.print(" Number of Non-weighted credits: ");
        NW_credits = scnr.nextDouble();
        System.out.print(" Non-weighted GPA: ");
        NW_gpa = scnr.nextDouble();
        System.out.print(" Number of weighted credits: ");
        W_credits = scnr.nextDouble();
        System.out.print(" Number of weighted GPA: ");
        W_gpa = scnr.nextDouble();
        
        
        
        
        System.out.println(" You have entered the following information: ");
        System.out.print(" Number of Non-weighted credits: ");
        System.out.printf("%8.4f", NW_credits);
        System.out.println();
        System.out.print(" Number of Non-weighted GPA: ");
        System.out.printf("%8.4f", NW_gpa);
        System.out.println();
        System.out.print(" Number of weighted credits: ");
        System.out.printf("%8.4f", W_credits);
        System.out.println();
        System.out.print(" Number of weighted gpa: ");
        System.out.printf("%8.4f", W_gpa);
        System.out.println();
        
         
        Overall_QP = NW_credits*NW_gpa + W_credits*W_gpa;
        Overall_credits = NW_credits + W_credits;
        Overall_gpa = Overall_QP/Overall_credits;
        
        System.out.print(" Calculated Overall Quality Points: ");
        System.out.printf("%8.4f", Overall_QP);
        System.out.println();
        System.out.print(" Calculated Overall Credits: ");
        System.out.printf("%8.4f", Overall_credits);
        System.out.println();
        System.out.print(" Calculated Overall GPA: ");
        System.out.printf("%8.4f", Overall_gpa);
        System.out.println();
        
        
        
        
        

        
        
        
        
        
               
        
               
        
        
        

	}

}
