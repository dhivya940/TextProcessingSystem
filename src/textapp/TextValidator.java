package textapp;

import java.util.Scanner;

public class TextValidator {
	public static void run()
	{
		Scanner sc = new Scanner(System.in);
				System.out.println("Enter text: ");
		String text = sc.nextLine();
		
		if(text.isEmpty())
			System.out.println("Invalid Empty Input");
		else if(text.length() <3)
			System.out.println("Invalid: Too short");
		else
			System.out.println("valid text");
			
	
	}

}
