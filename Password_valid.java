package string;
import java.util.regex.*;

import java.util.*;

public class Password_valid {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Password:");
		String password=sc.nextLine();
		if(password.matches("[a-zA-Z0-9@#$%&_!]{8}")) {
			System.out.println("Valid Password ");
		}
		else {
			System.out.println("Invalid");
		}

	}

}
//(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,}
