package level2_exception_handling_programs;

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
		try {
			System.out.println(a/b);
		}
		catch (ArithmeticException e) {
			// TODO: handle exception
			System.out.println("Enter valid 2nd number : ");
			b=sc.nextInt();
			System.out.println(a/b);
		}
		System.out.println("Main Ends");
	}
}
