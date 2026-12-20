package arr;
import java.util.*;

public class TwoMatrixEqual {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int r=sc.nextInt();
		int c=sc.nextInt();
		int arr1[][]=new int[r][c];
		int arr2[][]=new int[r][c];
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				arr1[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				arr2[i][j]=sc.nextInt();
				
			}
		}
		boolean equal=true;
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				if(arr1[i][j]!=arr2[i][j]) {
					equal=false;
					break;
				}
				
			}
		}
		if(equal) {
			System.out.println("Matrix are equal");
		}
		else {
			System.out.println("Not equal");
		}
		
		
		

	}

}
