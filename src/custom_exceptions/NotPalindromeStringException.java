package custom_exceptions;

public class NotPalindromeStringException extends RuntimeException
{
	@Override
	public String toString() {
		return getClass()+": Given String Is Not a Palindrome String";
	}
}
