package custom_exceptions_assignment;

public class NameMismatchException extends RuntimeException 
{
    @Override
    public String toString() {
        return getClass() + ": Name should contain two words";
    }
}
