package BasicPg;

import java.util.Scanner;

public class ReverseStringPg {

	public static void main(String[] args) {
		
		String str, reverse = "";

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        str = sc.nextLine();

        for (int i = str.length() - 1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);
        }

        System.out.println("Reversed string: " + reverse);

	}

}
