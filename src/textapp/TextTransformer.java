package textapp;
import java.util.Scanner;

public class TextTransformer {
	public static void run() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter text: ");
		String text = sc.nextLine();
		
		System.out.println("Uppercase: " + text.toUpperCase());
		System.out.println("Lowercase: " + text.toLowerCase());
		
	}

}
