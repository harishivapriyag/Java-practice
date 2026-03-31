
package basics;

public class PalindromeCheckIgnoreCase {

	public static void main(String[] args) {
		String str = "RaceCars";
		String rev = "";
		str = str.toLowerCase();
		for (int i = str.length() - 1; i >= 0; i--) {
			rev = rev + str.charAt(i);

		}
		if (str.equals(rev)) {
			System.out.println(rev + " is a Palindrome!");
		} else {
			System.out.println(rev + " is not a Palindrome!");
		}

	}

}
