package basics;

public class SwapNumbersUsingTemp {

	public static void main(String[] args) {
		int a = 10, b = 20;
		int temp; // temporary variable

		System.out.println("Before swapping : a = " + a + " b = " + b);

		temp = a; // store a's value in temp // temp =10
		a = b; // assign b's value to 'a' // a= 20
		b = temp; // assign temp's value (original value of 'a') to 'b' //b=10

		System.out.println("After swapping : a = " + a + " b = " + b);

	}

}