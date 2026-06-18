package custom_exceptions_assignment;

public class InvalidLocationException extends RuntimeException 
{
	@Override
	public String toString()
	{
		return getClass() + ": Location should be Bangalore, Hyderabad, or Pune";
	}
}
