package basics;

// Using Regular Expression (Regex)
public class PrintNumbersOnly {

	public static void main(String[] args) {
		String input = "abc123efg456xyz@789";
// Replaces everything that is NOT a digit with an empty string
		// remove letters & symbols
		String numbers = input.replaceAll("[^0-9]", "");
		// Prints only the digits
		System.out.println(numbers);
	}

}
