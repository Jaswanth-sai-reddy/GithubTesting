package custom_exceptions_assignment;

public class IDOutofBoundsException extends RuntimeException 
{
    @Override
    public String toString() 
    {
        return getClass() + ": ID should be a 6-digit even number";
    }
}
