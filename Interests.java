//Minseok Jo
//116308584
package hw2;

import java.util.Scanner;

public class Interests {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Loan amount: ");
		double loan = scanner.nextDouble();
		System.out.print("Number of years: ");
		int year = scanner.nextInt();

		System.out.println("Interest Rate\tMonthlyPayment\tTotal Payment");
		for (double i = 5.0; i <= 8.0; i += 0.125) {
			double monthlyInterestRate = i / 1200;
			double monthlyPayment = loan * monthlyInterestRate
					/ (1 - (Math.pow(1 / (1 + monthlyInterestRate), year * 12)));
			double totalPayment = monthlyPayment * year * 12;
			System.out.printf("%.3f%%\t\t%.2f\t\t%.2f\n", i, monthlyPayment, totalPayment);
		}

	}

}
