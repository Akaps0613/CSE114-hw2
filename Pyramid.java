//Minseok Jo
//116308584
package hw2;

import java.util.Scanner;

public class Pyramid {

	public static void main(String[] args) {
		Scanner scnaner = new Scanner(System.in);
		System.out.print("Enter the number of lines: ");
		int lines = scnaner.nextInt();

		for (int i = 1; i <= lines; i++) {
			// *2 is for the better looking
			for (int j = 0; j < (lines - i) * 4; j++) {
				System.out.print(" ");
			}
			for (int s = 0; s < i; s++) {
				System.out.printf("%4d", (int) Math.pow(2, s));
			}
			for (int y = i - 2; y >= 0; y--) {
				System.out.printf("%4d", (int) Math.pow(2, y));
			}
			System.out.println();
		}

	}

}
