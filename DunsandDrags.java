package lesson;


public class DunsandDrags {

	public static void main(String[] args) {
		int x = 0;
		double n = 0.0;
		int i = 0;
		int r = 0;
		System.out.println("This program will simulate a single roll of each type of dice.");
			n = Math.random();
			r = (int) (n*4+1);
			System.out.println("4 sided = " + r);
			n = Math.random();
			r = (int) (n*6+1);
			System.out.println("6 sided = " + r);
			n = Math.random();
			r = (int) (n*8+1);
			System.out.println("8 sided = " + r);
			n = Math.random();
			r = (int) (n*10+1);
			System.out.println("10 sided = " + r);
			n = Math.random();
			r = (int) (n*12+1);
			System.out.println("12 sided = " + r);
			n = Math.random();
			r = (int) (n*20+1);
			System.out.println("20 sided = " + r);
			n = Math.random();
			r = (int) (n*100+1);
			System.out.println("100 sided = " + r);

		

	}

}
