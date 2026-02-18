package StringClass;

import java.util.Scanner;

public class WordsReversePg {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a sentence:");
		String sentence = sc.nextLine();

		// Split sentence into words
		String[] words = sentence.split(" ");

		// Reverse the words
		for (int i = words.length - 1; i >= 0; i--) 
		{
		System.out.print(words[i] + " ");
		        
		}

	
	}

}

