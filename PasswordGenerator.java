//Minseok Jo
//116308584
package hw2;

import java.util.*;

public class PasswordGenerator {

	public static void main(String[] args) {

//		String lowercase = "abcdefghijklmnopqrstuvwxyz";
//		String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
//		String digits = "0123456789";
//		String specials = "!\"#$%&'()*+,-./";

		//i thought this would work better than what i did just now so i changed it
		String[] a = { "abcdefghijklmnopqrstuvwxyz", "ABCDEFGHIJKLMNOPQRSTUVWXYZ", "0123456789", "!\"#$%&'()*+,-./" };

		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter password length: ");
		int length = scanner.nextInt();
		System.out.print("Include at least one uppercase letter? (yes/no): ");
		String upper = scanner.next();
		System.out.print("Include at least one special character? (yes/no): ");
		String special = scanner.next();
		System.out.print("Include at least one digit? (yes/no): ");
		String digit = scanner.next();

		boolean needUpper = upper.equals("yes");
		boolean needSpecial = special.equals("yes");
		boolean needDigit = digit.equals("yes");
       
		String password = "";
		
		//here i tried to put all the necessary ones into the password once first
		if (needUpper) {
			password+=a[1].charAt((int) Math.random() * a[1].length());
		}
		if(needDigit) {
			password+=a[2].charAt((int) Math.random() * a[2].length());
		}
		if(needSpecial) {
			password+=a[3].charAt((int) Math.random() * a[3].length());
		}
		
		//and i create a new String that only contains allowed ones
		String allowed = a[0]; 
		if (needUpper) allowed += a[1];
		if (needSpecial) allowed += a[3];
		if (needDigit) allowed += a[2];
		
		//so now i can put a letter into the password randomly from the String "allowed"
	    for (int i = password.length(); i < length; i++) {
	    	password += allowed.charAt((int)(Math.random() * allowed.length()));
	    }
	    
	    //and i realized it looks weird as it always starts with upper, number and special, so i tried to mix it once again so it doesn't look weird.
	    char[] tempArr = password.toCharArray();
	    
	    for(int i=0;i<tempArr.length;i++) {
	    	int index = (int) (Math.random()*tempArr.length);
	    	char temp = tempArr[index];
	    	tempArr[index]=tempArr[i];
	    	tempArr[i]=temp;
	    	
	    }
	    String finalpw = "";
	    for(int i=0;i<tempArr.length;i++) {
	    	finalpw+=tempArr[i];
	    }
	    System.out.println(finalpw);
		

	}

}
