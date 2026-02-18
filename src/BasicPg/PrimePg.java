package BasicPg;

import java.util.Scanner;

public class PrimePg {

	public static void main(String[] args) {
		// prime or not
		
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num <= 1) {
            System.out.println(num + " is NOT a Prime number");
            return; // exit
        }

        int i;
        for (i = 2; i <= num / 2; i++) {
            if (num % i == 0) {
                break; // not prime
            }
        }

        if (i > num / 2) {
            System.out.println(num + " is a Prime number");
        } else {
            System.out.println(num + " is NOT a Prime number");
        }
	}

}
