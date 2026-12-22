package string;
import java.util.regex.*;

import java.util.*;

public class Validate_email {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Email:");
		String email=sc.nextLine();
		if(email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {
			System.out.println("Vaild Email");
		}
		else {
			System.out.println("Invalid");
		}

	}

}
