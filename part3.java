package lesson;
import java.util.Scanner; 
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;


public class part3 {
	public static Scanner input;
	public static Scanner commands;
	public static File file;
	
	static final int BOOLEAN = 1;
	static final int NUMBER = 2;
	static final int NULL = 3; 
	static final int LIST = 4;
	
	public static void main(String[] args) throws Exception {
		input = new Scanner(System.in);
		File file = new File("Commands.txt");
		commands = new Scanner(file);

		
		
		int numberExpressions = commands.nextInt(); 
		for (int i = 0; i < numberExpressions; i++) {
			MultiList result = evalExpr();
			System.out.println(result);
		} 
		
	} 
	public static void printCdr(MultiList expression) {
		if (expression.type == NULL)
			System.out.print(") ");
		else {
		printCar(expression.car);
		printCdr(expression.cdr);
		}
	}
	public static void printCar(MultiList expression) {
		if(expression.type == LIST) {
			System.out.print("( ");
			printCar(expression.car);
			printCdr(expression.cdr);
		}
		else if (expression.type == NULL)
			System.out.print("( ) ");
		else 
			if(expression.type == BOOLEAN) 
				System.out.print( (expression.value == 0? "#f " : "#t "));
			else
			   System.out.print(expression.value + " ");
	}
	
	public static MultiList readCar() {
		MultiList current = new MultiList();
		String token = input.next();      
		if(getNumber(token) != null) { 
			current.type = NUMBER; //atom
			current.value = getNumber(token); //this is not working don't know why
			return current;
		}
		if(token.contentEquals("#t")) {
			current.type = BOOLEAN; 
			current.value = 1;
			return current;
		}
		if(token.contentEquals("#f")) {
			current.type = BOOLEAN; 
			current.value = 0;
			return current;
		}
		if(token.contentEquals("(")) {
			current.type = LIST; 
			current.car = readCar();      
			if(current.car != null) {
			   current.cdr = readCdr();    
			}
			else
				current.type = NULL;
			return current;
		}
		
		if(token.contentEquals(")")) {
			current.type = NULL;
			return null;
		}
		return current;	
		}
	public static MultiList readCdr() {
		MultiList temp = new MultiList();
		temp.type = LIST;
		temp.car = readCar();				
		if (temp.car != null)
			temp.cdr = readCdr();    
		else
			temp.type = NULL;
		
		return temp;
	}
	
	public static MultiList evalExpr() {     
		MultiList expr = null;
		String token = commands.next();
		token = commands.next();
		System.out.println("Eval = " + token);
		if(token.contentEquals("(")) {   
			System.out.println("token is a left parenthesis. This should not have happened.");
		}
		if(token.contentEquals(")")) {  
		}
		else if(token.contentEquals("car")) {
			expr = car();
			commands.next();
		}	
		else if(token.contentEquals("cdr")) {
			expr = cdr();
			commands.next();
		}
		else if(token.contentEquals("equal?")) {
			expr = isEqual();
			commands.next();
		}
		else if(token.contentEquals("null?")){
			expr = isNull();
			commands.next();	
		}
		else if(token.contentEquals("atom?")) {
			expr = atom();
			commands.next();
		}
		else if(token.contentEquals("=")) {
			expr = equal();
			commands.next();
		}
		else if (token.contentEquals("print")){
			expr = print();
			commands.next();
		}
		else if (token.contentEquals("read")) {
			expr = read();
			commands.next();
		}
		else if(token.contentEquals("list-ref")) {
			expr = listRef();
			commands.next();
		}
		else if(token.contentEquals("length")) {
			expr = lengthl();
			commands.next();
		}
		else if(token.contentEquals("cons")) {
			expr = cons();
			commands.next();
		}
		else if(token.contentEquals("append")) {
			expr = append();
			commands.next();
		}
		else if(token.contentEquals("list")) {
			expr = list();
			commands.next();
		}
		else if(token.contentEquals("list?")) {
			expr = isList();
			commands.next();
		}
		else if(token.contentEquals("boolean?")) {
			expr = isBoolean();
			commands.next();
		}
		else if(token.contentEquals("number?")) {
			expr = isNumber();
			commands.next();
		}
		else if(token.contentEquals("zero?")) {
			expr = isZero();
			commands.next();
		}
		else if(token.contentEquals("even?")) {
			expr = isEven();
			commands.next();
		}
		else if(token.contentEquals("odd?")) {
			expr = isOdd();
			commands.next();
		}
		else if(token.contentEquals("and")) {
			expr = and();
			commands.next();
		}
		else if(token.contentEquals("or")) {
			expr = or();
			commands.next();
		}
		else if(token.contentEquals("not")) {
			expr = not();
			commands.next();
		}
		else if(token.contentEquals("*")) {
			expr = times();
			commands.next();
		}
		else if(token.contentEquals("+")) {
			expr = plus();
			commands.next();
		}
		else if(token.contentEquals("-")) {
			expr = minus();
			commands.next();
		}
		else if(token.contentEquals("/")) {
			expr = division();
			commands.next();
		}
		else if(token.contentEquals("%")) {
			expr = mod();
			commands.next();
		}
		else if(token.contentEquals("^")) {
			expr = power();
			commands.next();
		}
		return expr; 
	}
	
	
	public static Integer getNumber(String str) {
		try {
			int number = Integer.parseInt(str);
			return new Integer(number);
		}
		catch(Exception e){return null;}
	}
	
	//methods for each expression
	
	public static MultiList car(){
		MultiList arg;	
		arg = evalExpr();
		return arg.car;
	} 
	
	public static MultiList cdr() {
		MultiList arg = evalExpr();
		return arg.cdr;
	}
	
	public static MultiList isNull() {				
		MultiList result = new MultiList();
		result.type = BOOLEAN;
		MultiList arg = evalExpr();
		if(arg.type == NULL) {result.value = 1;}             
		else {result.value = 0;}
		return result;
	}  
	public static MultiList atom() {
		MultiList result = new MultiList();
		result.type = BOOLEAN;
		MultiList arg = evalExpr();
		if(arg.type == NUMBER || arg.type == BOOLEAN) {result.value = 1;} //returns true if arg is an atom(number or boolean)
		else {result.value = 0;}
		return result;
	}
	
	public static MultiList read() {
		MultiList list = new MultiList();
		System.out.print("Please enter an s-expression: ");
		list  = readCar();
		return list;
	}
	public static MultiList print() {
		MultiList print;
		print = evalExpr(); 
        printCar(print);
		return print;
	}
	public static MultiList equal() {
		MultiList result = new MultiList();
		result.type = BOOLEAN;
		MultiList arg1 = evalExpr();
		MultiList arg2 = evalExpr();
		if(arg1.type == arg2.type && (arg1.type == NUMBER || arg1.type == BOOLEAN || arg1.type == NULL && arg1.value == arg2.value)) {result.value = 0;} 
		else {result.value = 1;}
		return result;
	}
	
	
	//equal helper
	public static boolean equalHelper(MultiList arg1, MultiList arg2) {
		if(arg1.type == NUMBER) {  
			if(arg2.type == NUMBER) {
				return arg1.value == arg2.value;
			}
			else {return false;}
		}
		if(arg1.type == BOOLEAN) { 
			if(arg2.type == BOOLEAN) {
				return arg1.value == arg2.value;
			}
			else {return false;}
		}
		if(arg1.type == NULL && arg2.type == NULL) { 
			return true;
		}
		return equalHelper(arg1.car, arg2.car) && equalHelper(arg1.cdr, arg2.cdr);
		
	}

	public static MultiList isEqual() {    
		MultiList result = new MultiList();
		MultiList arg1 = evalExpr();
		if (arg1 == null) {System.out.println("arg1 is null");}
		MultiList arg2 = evalExpr();
		if (arg2 == null) {System.out.println("arg2 is null");}
		result.type = BOOLEAN;
		if (equalHelper(arg1, arg2)) {
			result.value = 1;
		}
		
		else {result.value = 0;}
		return result;
		}
	
	//part 3
	
	
	public static MultiList listRef() {  
		MultiList result = new MultiList();
		MultiList list = evalExpr();
		MultiList number = evalExpr();
		int i = 0;
		while(i < number.value) {
			list = list.cdr;
			i++;
			result = list;
		}
		return result.car;
	}
	
	
	public static MultiList lengthl() {  
		MultiList result = new MultiList();
		MultiList list = evalExpr();
		result.type = NUMBER;
		result.value = 0;
		while(list.type!= NULL) {
			list = list.cdr;
			result.value = result.value + 1;
		}
		return result;
	}
	public static MultiList cons() {
		MultiList expr = evalExpr();
		MultiList list = evalExpr();
		MultiList result = new MultiList();
		result.type = LIST;
		result.car = expr;
		result.cdr = list;
		return result;
	}
	public static MultiList append() {
		MultiList list1 = evalExpr();
		MultiList list2 = evalExpr();
		MultiList result = new MultiList();
		result.type = LIST;
		result.car = list1;
		result.cdr = list2;
		return result;
	}
	
	public static MultiList list() {
        MultiList result = new MultiList();
        MultiList current = new MultiList();
        result.type = LIST;
        current = result;
		while (!commands.hasNext("[)]")) {
			MultiList expr = evalExpr();
			current.car = expr;
			current.cdr = new MultiList();
			current = current.cdr;
		}
		MultiList N = evalExpr();
									//read right parenthesis somehow (don't know how)
		return result;
	}
	
	
	public static MultiList isList() {
		MultiList result = new MultiList();
		result.type = BOOLEAN;
		MultiList arg = evalExpr();
		if(arg.type == LIST || arg.type == NULL) {result.value = 1;}             
		else {result.value = 0;}
		return result;
	}
	public static MultiList isBoolean() {
		MultiList result = new MultiList();
		result.type = BOOLEAN;
		MultiList arg = evalExpr();
		if(arg.type == BOOLEAN) {result.value = 1;}             
		else {result.value = 0;}
		return result;
	}
	
	public static MultiList isNumber() {
		MultiList result = new MultiList();
		result.type = BOOLEAN;
		MultiList arg = evalExpr();
		if(arg.type == NUMBER) {result.value = 1;}             
		else {result.value = 0;}
		return result;
	}
	public static MultiList isZero() {
		MultiList result = new MultiList();
		result.type = BOOLEAN;
		MultiList arg = evalExpr();
		if(arg.type == NUMBER && arg.value == 0) {result.value = 1;}             
		else {result.value = 0;}
		return result;
	}
	public static MultiList isEven() {
		MultiList result = new MultiList();
		result.type = BOOLEAN;
		MultiList arg = evalExpr();
		if(arg.type == NUMBER && arg.value %2 == 0) {result.value = 1;}             
		else {result.value = 0;}
		return result;
	}
	public static MultiList isOdd() {
		MultiList result = new MultiList();
		result.type = BOOLEAN;
		MultiList arg = evalExpr();
		if(arg.type == NUMBER && arg.value %2 != 0) {result.value = 1;}             
		else {result.value = 0;}
		return result;
	}
	public static MultiList and() {
		MultiList boolean1 = evalExpr();
		MultiList boolean2 = evalExpr();
		MultiList result = new MultiList();
		result.type = BOOLEAN;
		result.value = boolean1.value * boolean2.value;
		return result;
		
	}
	public static MultiList or() {
		MultiList boolean1 = evalExpr();
		MultiList boolean2 = evalExpr();
		MultiList result = new MultiList();
		result.type = BOOLEAN;
		result.value = boolean1.value + boolean2.value;
		return result;
		
	}
	public static MultiList not() {
		MultiList boolean1 = evalExpr();
		MultiList result = new MultiList();
		result.type = BOOLEAN;
		if(boolean1.value == 0) { result.value = 1; }
		else{result.value = 0;}
		return result;
		
	}
	public static MultiList times() { 
		MultiList operand1 = evalExpr();
		MultiList operand2 = evalExpr();
		MultiList result = new MultiList();
		result.type = NUMBER;
		result.value = operand1.value * operand2.value;
		return result;
	}
	public static MultiList plus() {     
		MultiList operand1 = evalExpr();
		MultiList operand2 = evalExpr();
		MultiList result = new MultiList();
		result.type = NUMBER;
		result.value = operand1.value + operand2.value;
		return result;
		
	}
	
	public static MultiList minus() {
		MultiList operand1 = evalExpr();
		MultiList operand2 = evalExpr();
		MultiList result = new MultiList();
		result.type = NUMBER;
		result.value = operand1.value - operand2.value;
		return result;

	}
	public static MultiList division() {
		MultiList operand1 = evalExpr();
		MultiList operand2 = evalExpr();
		MultiList result = new MultiList();
		result.type = NUMBER;
		result.value = operand1.value / operand2.value;
		return result;
	}
	public static MultiList mod() {
		MultiList operand1 = evalExpr();
		MultiList operand2 = evalExpr();
		MultiList result = new MultiList();
		result.type = NUMBER;
		result.value = operand1.value % operand2.value;
		return result;
		
	}
	public static MultiList power() {
		MultiList operand1 = evalExpr();
		MultiList operand2 = evalExpr();
		MultiList result = new MultiList();
		result.type = NUMBER;
		result.value = operand1.value ^ operand2.value;
		return result;
		
	}
	

}
