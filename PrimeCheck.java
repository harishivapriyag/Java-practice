package sep10_25.day1;

public class PrimeCheck {

	public static void main(String[] args) {

		int num = 7;
		boolean isPrime = true;
		for (int i = 2; i <= num - 1; i++) {
			if (num % i == 0) {
				System.out.println(num + " is not a Prime number!");
				isPrime = false;
				break;
			}
		}
		if (isPrime) {
			System.out.println(num + " is a Prime number!");
		}

	}

}
