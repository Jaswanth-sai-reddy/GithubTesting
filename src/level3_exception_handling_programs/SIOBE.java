package level3_exception_handling_programs;
import java.util.Scanner;

public class SIOBE {
	
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		String s ="Java";
		System.out.println("Enter index to get the element : ");
		int idx = sc.nextInt();
		try {
			System.out.println(s.charAt(idx));
		} catch (StringIndexOutOfBoundsException e) {
			// TODO Auto-generated catch block
			System.out.println("Please enter valid index to get the element : ");
			idx=sc.nextInt();
			try {
				System.out.println(s.charAt(idx));
			} catch (StringIndexOutOfBoundsException e2) {
				// TODO: handle exception
				System.out.println("Please enter valid index to get the element : ");
				idx=sc.nextInt();
				System.out.println(s.charAt(idx));
			}
		}
	}

}
