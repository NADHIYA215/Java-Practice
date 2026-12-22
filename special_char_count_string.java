package string;

import java.util.Scanner;

public class special_char_count_string {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string:");
		String s=sc.nextLine();
		int count=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(!Character.isLetterOrDigit(ch)) {
				count++;
			}
		}
		System.out.println("Number of Special character:"+count);

	}

}
