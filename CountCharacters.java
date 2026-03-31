package basics;

public class CountCharacters {

	public static void main(String[] args) {
		String str = "Automation Testing"; // AutomationTesting = 17
		// Automation Testing = 18
		int count = 0;
		for (char c : str.toCharArray()) {
			count++;
		}
		System.out.println("Total Characters : " + count);
	}

}
