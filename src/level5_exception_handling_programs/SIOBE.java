package level5_exception_handling_programs;

import java.util.Scanner;

public class SIOBE {
	
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		String s ="Java";
		System.out.println("Enter index to get the element : ");
		int idx = sc.nextInt();
		int chance=0;
		while(true) {
			try {
				System.out.println(s.charAt(idx));
				break;
			} catch (StringIndexOutOfBoundsException e) {
				if(chance==3) {
					System.out.println("You have reached your maximum chances ......");
					break;
				}
				else {
				System.out.println("You have "+(3-chance)+" chances ....");
				System.out.println("Please enter valid index to get the element : ");
				idx=sc.nextInt();
				chance++;
				}
			}
		}
	}

}
