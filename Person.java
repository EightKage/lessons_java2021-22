public class Person{


 public int id;
 public String name;
 public int salary;
public Person(int id, String name, int salary) {this.id = id; this.name= name; this.salary=salary;}
 public void print() {System.out.println(id+ " " + name + " " + salary);}
 public void CheckSalary() {
  int count = 0;
  int a = 0;
  char l = ' ';
  a = name.charAt(0);
  switch(a) {
  case 'a':
  case 'e':
  case 'i':
  case 'o':
  case 'u':
  case 'A':
  case 'E':
  case 'I':
  case 'O':
  case 'U':
  salary = salary + 1000;
  
  default: 
   count = name.length();
   count --;
   a = name.charAt(count);
   switch(a) {
   case 'a':
   case 'e':
   case 'i':
   case 'o':
   case 'u':
   case 'A':
   case 'E':
   case 'I':
   case 'O':
   case 'U': 
   salary = salary - 500;
   default: 
    salary = salary;
   }
 
  
  }
  
 }
}
