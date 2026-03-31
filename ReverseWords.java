package basics;

import java.util.Iterator;

public class ReverseWords {

	public static void main(String[] args) {

		String str = "Automation Testing : Java, Selenium";
		String[] words = str.split(" ");
		// System.out.println(words);
		int length = str.length();
		System.out.println(length);
		// To change the string into lowercase
		String lowerCase = str.toLowerCase();
		System.out.println(lowerCase);
		for (int i = words.length - 1; i >= 0; i--) {
			// System.out.println(words[i]);
			System.out.print(words[i] + " ");

		}
	}

}
