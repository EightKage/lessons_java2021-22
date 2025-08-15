package lesson;
import java.util.LinkedList;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;

public class JavaList2 {
	public static Scanner input;
	public static Scanner people;
	public static Scanner enemy;
	public static File list;
	public static File enemies;
	public static LinkedList<Person> People1 = new LinkedList<Person>();
	public static ArrayList<Person> Enemies1 = new ArrayList<Person>();
	public static ArrayList<String> nameList = new ArrayList<String>();



	public static void main(String[] args) throws Exception {
		// TODO Auto-generated stub
		input = new Scanner(System.in);
		File list = new File("C:\\Users\\SFU\\eclipse-workspace\\helloWorld\\src\\");
		people = new Scanner(list);
		File enemies = new File("enemies.txt");
		enemy = new Scanner(enemies);

		//read the people into a list
		while (people.hasNext()){
			int id = people.nextInt();
			String name = people.next();
			int salary = people.nextInt();
			People1.add(new Person(id,name,salary));
		}
		
		//print the list of people
		for(Person e: People1) 
		{
			e.print();
		}
		System.out.println();
		
		//read the enemies into a list
		while (enemy.hasNext()){
			String name = enemy.next();
			Enemies1.add(new Person(0, name, 0));
		}
		
		

		for(int i = 0; i<People1.size(); i++) 
		{       //vowels
			People1.get(i).CheckSalary();
		}
		
		System.out.println("After salary changes: ");   //printing list after salaries have changed
		for(Person e: People1) 
		{
			e.print();
		}
		System.out.println();
		People1.addLast(new Person(4, "Jasir ", 50000)); //adding Jasir to list
		for(Person e: People1) 
		{
			e.print();
		}
		for(int i = 0; i<Enemies1.size(); i++) {        //delete enemies
			String delete = Enemies1.get(i).name;
			for(int x = 0; x<Enemies1.size(); x++) {
				String delete1 = nameList.get(x);
				if(delete.contentEquals(delete1))
				{
					People1.remove(x);
				}
			}
		}
		System.out.println();
		for(Person e: People1) 
		{
			e.print();
		}
		
	}
	public static Integer getNumber(String str) {
		try {
			int number = Integer.parseInt(str);
			return new Integer(number);
		}
		catch(Exception e){return null;}

		
		}
	
}

	
