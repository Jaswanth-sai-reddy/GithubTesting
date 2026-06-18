package custom_exceptions;

public class Login {
	public static void main(String[] args) {
		String username="Admin";
		int password=123;
		if(username.equals("Admin")) {
			if(password==123) {
				System.out.println("Login sucessful ...");
			}
			else {
				//exception
				InvalidPasswordException ipe = new InvalidPasswordException();
				throw ipe;//toString()
			}
		}
		else {
			//exception
			InvalidUserNameException iune = new InvalidUserNameException();
			throw iune;//toString()
		}
	}
}
