package string;

public class Search_for_character {

	public static void main(String[] args) {
		String s="Hello";
		char ch='e';
		boolean found=false;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==ch) {
				 found=true;
				break;
			}
			if(found=true) {
				System.out.print("Character is found");
			}
			else {
				System.out.print("Character is Not found");
				
			}
		}

	}

}
