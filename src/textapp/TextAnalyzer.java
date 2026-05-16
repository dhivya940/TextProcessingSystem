package textapp;
import java.util.Scanner;

public class TextAnalyzer {
	public static void run() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter text: ");
		String text = sc.nextLine();
		
		int words = text.trim().split("\\s+").length;
		int chars = text.replace(" " , "").length();
		
		System.out.println("Words: " + words);
		System.out.println("Characters: " +chars);
				
	}

}

