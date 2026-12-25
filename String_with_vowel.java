package string;
import java.util.*;

public class String_with_vowel {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string:");
		String s=sc.nextLine();
		String word[]=s.split("\\s");
		int count=0;
		for(int i=0;i<word.length;i++) {
			char ch=word[i].charAt(0);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
				count++;
			}
			
		}
		System.out.println(count+" ");
		

	}

}
