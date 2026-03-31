package basics;

public class Factorial {

	public static void main(String[] args) {
		//variable to find the factorial
		int num = 10;
		// variable to store the result
		int fact = 1;
		// loop runs from 1 to num
		for (int i = 1; i <= num; i++) {
			fact *= i; // fact = fact * i;
		}
		System.out.println("The factorial of " + num + " is " + fact);

	}
}