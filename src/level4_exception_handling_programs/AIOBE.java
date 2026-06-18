package level4_exception_handling_programs;

import java.util.Scanner;

public class AIOBE {
	
		public static void main(String[] args) {
			System.out.println("Main Starts");
			Scanner sc = new Scanner(System.in);
			int[] a = {1,3,1,7,6};
			System.out.println("Enter the index to get the element : ");
			int idx=sc.nextInt();
			while(true) {
				try {
					System.out.println(a[idx]);
					break;
				} catch (ArrayIndexOutOfBoundsException e) {
					// TODO: handle exception
					System.out.println("Please enter valid index to get the element : ");
					idx=sc.nextInt();;
				}
			}
			System.out.println("Main Ends");
		}

}
