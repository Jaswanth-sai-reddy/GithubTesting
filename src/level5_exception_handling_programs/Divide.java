package level5_exception_handling_programs;

import java.util.Scanner;

public class Divide 
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Main Starts");
		System.out.println("Enter 1st number :");
		int a = sc.nextInt();
		System.out.println("Enter 2nd number :");
		int b = sc.nextInt();
		int chance=0;
		while(true) {
			try {
				System.out.println(a/b);
				break;
			} catch (ArithmeticException e) {
				// TODO: handle exception
				if(chance==3) {
					System.out.println("You have reached your maximum chances ......");
					break;
				}
				else {
					System.out.println("You have "+(3-chance)+" chances ....");
					System.out.println("Re-Enter valid 2nd number ⭐⭐⭐");
					b=sc.nextInt();
					chance++;
				}
			}
		}
		System.out.println("Main Ends");
	}
}
