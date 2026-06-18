package custom_exceptions_assignment;

public class SalaryOutofRangeException extends RuntimeException 
{
	@Override
		public String toString() 
	{
     return getClass() + ": Salary should be between 25000 and 100000";
    }
}
