package lesson;
import java.util.Scanner;


public class WorkoutHeartRateCalc {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		
		int age= 0;
		String name = "blank";
		double maxHeart = 0;
		double midHeart = 0;
		double lowHeart = 0;
		double midHeart1 = 0;
		double lowHeart1 = 0;
		
		
		
		System.out.println("By: Nnamdi Onyemelukwe ");
	    System.out.println(" Workout Heart Rate Calaculator ");
	    System.out.println(" This program is going to display and will calculate a range for a clients heart rate as they workout and will ask for the client's age and then calculate their max heart rate and then give a range for a Moderate intensity workout (50 to 70 percent of their max heart rate) and a Vigorous intensity workout (70 to 85 percent of their max heart rate). ");
	    System.out.println("What is the clients name: ");
		name = scnr.nextLine();
		System.out.println(" What is the clients current age: ");
		age = scnr.nextInt();
		maxHeart = 220-age;
		System.out.println("Client Name:" +name);
		System.out.println("Client Age:" +age);
		System.out.println(" Clients MaxHeart rate is: "+maxHeart);
		System.out.println("WARNING: Anything over" +maxHeart+ " would be dangerous!");
		lowHeart = maxHeart * .50;
		lowHeart1 = maxHeart * .7;
		midHeart =  maxHeart * .7;
		midHeart1 =  maxHeart * .85;
		System.out.println(" Heart Rate for a Moderate Intensity Workout should be between " +lowHeart+ "and" +midHeart );
		System.out.println("Heart Rate for a Vigorous Intensity Workout should be between" +lowHeart1+ "and" +midHeart1 );
		
		
		
	

	}

}
