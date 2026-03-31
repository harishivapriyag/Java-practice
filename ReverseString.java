package basics;

public class ReverseString {

	public static void main(String[] args) {
		String str = "Automation"; // input string
		// Total length is 10 [indices 0-9]
		String rev = ""; // starts an empty String to build the reversed result

		// i goes from str.length()-1 (last index) down to 0
		// while iterating through this loop it goes around the string one by one
		// downwards
		for (int i = str.length() - 1; i >= 0; i--)

		{
			rev = rev + str.charAt(i); // takes the character at position i, converts it to a String, concatenates it
										// to rev, and assigns the new String back to rev
		}
		System.out.println("Reversed String is : " + rev);
	}

}
