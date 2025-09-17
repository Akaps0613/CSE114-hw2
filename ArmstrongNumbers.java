//Minseok Jo
//116308584
package hw2;

import java.util.Scanner;

public class ArmstrongNumbers {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the lower limit: ");
		int lower = scanner.nextInt();
		System.out.print("Enter the upper limit: ");
		int upper = scanner.nextInt();
		System.out.printf("The Armstrong numbers between %d and %d are: ", lower, upper);

		for (int i = lower; i <= upper; i++) {
			int length = String.valueOf(i).length();
			int sum = 0;
			int temp = i;

			while (temp > 0) {
				int digit = temp % 10;
				sum += Math.pow(digit, length);
				temp = temp / 10;
			}

			if (sum == i) {
				System.out.print(i + " ");
			}

		}
	}

}
