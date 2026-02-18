package BasicPg;

import java.util.Scanner;

public class CountVowelsPg {

	public static void main(String[] args) {
		// count the number of vowels in a given String

		/*String str;
        int count = 0;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        str = sc.nextLine();

        //str = str.toLowerCase(); // Convert to lowercase for simplicity

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }

        System.out.println("Number of vowels in the string: " + count); */
		
		 Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a string: ");
	        String str = sc.nextLine();

	        int count = 0;

	        for (int i = 0; i < str.length(); i++) {
	            char ch = Character.toLowerCase(str.charAt(i)); // convert to lowercase
	            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
	                count++;
	            }
	        }

	        System.out.println("Number of vowels: " + count);
        
        
        
	}

}
