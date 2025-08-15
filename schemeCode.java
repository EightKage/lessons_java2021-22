package lesson;

public class schemeCode {

	public static int f(int n) {
		if(n == 0)
			return 0;
		if (n< 0)
			return -1;
		return n + f(n - 1);
	}
	public static int g(int a, int b) {
		if(a == 0)
			return b;
		if(b == 0)
			return a;
		return 2 + g(a-1, b-1);

	}

}
