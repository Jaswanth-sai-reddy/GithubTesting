package custom_exceptions_assignment;

public class InvalidDesignationException extends RuntimeException 
{
	@Override
	public String toString() 
	{
		return getClass() + ": Designation should be Developer, Tester, or DBA";
	}
}