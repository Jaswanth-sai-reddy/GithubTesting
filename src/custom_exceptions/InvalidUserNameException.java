package custom_exceptions;

public class InvalidUserNameException extends RuntimeException
{
	@Override
	public String toString() {
		return getClass()+": You Have Entered Invalid Username";
	}
}
