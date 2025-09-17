//Minseok Jo
//116308584
package hw2;

import java.util.ArrayList;
import java.util.Scanner;

public class PerfectNumber {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the upper limit: ");
		int upper = scanner.nextInt();
		System.out.printf("The perfect numbers below %d are: ", upper);
		for (int i = 1; i < upper; i++) {
			int sum = 0;
			for (int j = 1; j < i; j++) {
				if (i % j == 0) {
					sum += j;
				}
			}

			if (sum == i) {
				System.out.print(i + " ");
			}
		}
	}
}
