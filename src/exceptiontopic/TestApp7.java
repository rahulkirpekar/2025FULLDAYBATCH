package exceptiontopic;

import java.util.Scanner;

//Raise Custom exception---UnChecked Exception
public class TestApp7 
{
	public static void isValidAgeForVote(int age) //throws InvalidAgeException2
	{
		if (age < 18) 
		{
			// raise exception---Checked Exception
			throw new InvalidAgeException2("\n\"Invalid Age,\n\tPlease enter valid Age.\"");
			
		} else 
		{
			System.out.println("Welcome for Vote...1");
		}
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Age for Vote : ");
		int age  = sc.nextInt();
		
//		isValidAgeForVote(age);
		
		try 
		{
			isValidAgeForVote(age);
		} 
		catch (InvalidAgeException2 e) 
		{
			e.printStackTrace();
		}
		System.out.println("General Statements");
	}
}
