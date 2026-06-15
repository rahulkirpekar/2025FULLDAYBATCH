package exceptiontopic;

// Custom / User Defined Excepton ===> Unchecked Exception
public class InvalidAgeException2 extends RuntimeException
{
	public InvalidAgeException2(String msg)
	{
		super(msg);
	} 
}
