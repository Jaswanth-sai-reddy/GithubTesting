package custom_exceptions;

import java.util.Scanner;

public class Palindrome 
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string : ");
		String s = sc.next();
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			rev+=s.charAt(i);
		}
		if(rev.equals(s)) {
			System.out.println("String "+s+" is a palindrome");
		}
		else {
			NotPalindromeStringException npse= new NotPalindromeStringException();
			throw npse;//toString()
		}
	}
}
