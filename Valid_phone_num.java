package string;
import java.util.regex.*;
import java.util.*;

public class Valid_phone_num {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Mobile number:");
		String mobile=sc.nextLine();
		if(mobile.matches("[0-9]{10}")) {
			System.out.println("Valid number");
		}
		else {
			System.out.println("Invalid");
		}

	}

}
