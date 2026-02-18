package BasicPg;

import java.util.Scanner;

public class AlphabetPg {

	public static void main(String[] args) {
		// given character is an alphabet or not
		
		 char ch;

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a character: ");
	        ch = sc.next().charAt(0);

	        if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
	            System.out.println(ch + " is an Alphabet");
	        } else {
	            System.out.println(ch + " is NOT an Alphabet");
	        }

	}

}
