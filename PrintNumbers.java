package basics;
// Using Character.isDigit() (Most Common)
// Class Declaration
public class PrintNumbers {
// Main Method
	public static void main(String[] args) {
		// Input String
		String input = "abc123xyz456@789";
		// Loop Through Each Character in the string.
		// This ensures we examine every character in the string one by one.
		for (int i = 0; i < input.length(); i++) {
			// Extract Character
			char ch = input.charAt(i); // Retrieves the character at position i

			// Check if the Character is a Digit-using Character.isDigit() [built-in Java
			// method]
			// If ch is a digit, the condition is true; otherwise, false.

			if (Character.isDigit(ch)) {
				// If true, Print the Digit
				System.out.print(ch); // Prints without moving to a new line (so digits appear side by side).
			}
		}
	}

}
