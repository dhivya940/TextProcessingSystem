package textapp;

import java.util.Scanner;

public class TextSearchReplace {
	public static void run() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter text: ");
		String text = sc.nextLine();
		
		System.out.println("Search word: ");
		String s = sc.nextLine();
		System.out.println("Replace with: ");
		String r = sc.nextLine();
		
		if (text.contains(s))
			System.out.println("Result: " + text.replace(s, r));
		else
			System.out.println("word not found");
		
	}

}
