package string;
import java.util.*;

public class long_and_short_string {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String:");
		String s=sc.nextLine();
		String arr[]=s.split(" ");
		String longest=arr[0];
		String shortest=arr[0];
		for(int i=0;i<arr.length;i++) {
			
				if(arr[i].length()>longest.length()) {
					longest=arr[i];
				}
				if(arr[i].length()<shortest.length()) {
					shortest=arr[i];
					
				}
			
		}
		System.out.println("Longest string:"+longest);
		System.out.println("Shortest string:"+shortest);
		
		

	}

}
