package basics;

public class PalindromeCheck {

	public static void main(String[] args) {
		String str = "Madam";
		String rev = new StringBuilder(str).reverse().toString();
		if (str.equals(rev)) {
			System.out.println("This is a Palindrome!");
		} else {
			System.out.println("This is not a Palindrome!");
		}
	}

}
