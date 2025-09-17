//Minseok Jo
//116308584
package hw2;

import java.util.ArrayList;
import java.util.Scanner;

public class LongestCommonPrefix {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the first string: ");
		String a = scanner.nextLine();
		System.out.print("Enter the second string: ");
		String b = scanner.nextLine();

		int length = Math.min(a.length(), b.length());
		String answer = "";

		for (int i = 1; i <= length; i++) {
			String x = a.substring(0, i);
			if (b.contains(x)) {
				answer = x;
			}
		}

		if (answer.equals("")) {
			System.out.printf("%s and %s have no common prefix.", a, b);
		} 
		else {
			System.out.print("The common prefix is " + answer);
		}

	}

}
