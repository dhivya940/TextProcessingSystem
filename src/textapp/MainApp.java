package textapp;
import java.util.Scanner;

public class MainApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choice;
		
		do {
		System.out.println("\n--- TEXT PROCESSING SYSTEM ---");
		System.out.println("1. Validate Text");
		System.out.println("2. Analyze Text");
		System.out.println("3. Transform Text");
		System.out.println("4. Search & Replace");
		System.out.println("5. Exit");
		System.out.println("Choose Option");
		
		choice = sc.nextInt();
		sc.nextLine();
		
		
		switch(choice){
			case 1: TextValidator.run(); break;
			case 2: TextAnalyzer.run(); break;
			case 3: TextTransformer.run(); break;
			case 4: TextSearchReplace.run(); break;
			case 5: System.out.println("Application Closed"); break;
			default: System.out.println("Invalid choice");
		}

		}while(choice != 5);

	}

}
