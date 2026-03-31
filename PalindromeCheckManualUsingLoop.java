package basics;

public class PalindromeCheckManualUsingLoop {

	public static void main(String[] args) {
		// String str = "12321";
		String str = "MADAM";
		String rev = "";
		for (int i = str.length() - 1; i >= 0; i--) {
			rev = rev + str.charAt(i);
		}
		if (str.equals(rev)) {
			System.out.println(rev + " is a Palindrome!");
		} else {
			System.out.println(rev + "is not a Palindrome!");
		}

	}

}
