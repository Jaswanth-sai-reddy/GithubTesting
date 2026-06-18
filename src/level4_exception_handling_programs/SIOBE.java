package level4_exception_handling_programs;

import java.util.Scanner;

public class SIOBE {
	
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		String s ="Java";
		System.out.println("Enter index to get the element : ");
		int idx = sc.nextInt();
		while(true) {
			try {
				System.out.println(s.charAt(idx));
				break;
			} catch (StringIndexOutOfBoundsException e) {
				// TODO: handle exception
				System.out.println("Please enter valid index to get the element : ");
				idx=sc.nextInt();
			}
		}
	}

}
