package basic;

import java.util.Scanner;

public class TestApp4 
{
	public static void main(String[] args) 
	{
		// Conditional Statements
		// 1. Simple if
		// 2. if..else
		// 3. ladder if..else
		// 4. Nested if.else
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter No : ");
		int no = sc.nextInt();
		
		if(no > 0) 
		{
			System.out.println("No is Positive : " + no);
			
		}else if(no < 0)
		{
			System.out.println("No is Negative : " + no);
		}else 
		{
			System.out.println("No is Zero : " + no);
		}
	}
}
