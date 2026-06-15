package exceptiontopic;

import java.util.Scanner;

public class TestApp5 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter No1 : ");
		int no1 = sc.nextInt();
		System.out.println("Enter No2 : ");
		int no2 = sc.nextInt();
		
		int ans =0;
		
		try 
		{
			// raise exception java code
			ans = no1 / no2;
			
		}
		catch(ArithmeticException e) 
		{
			System.out.println("Exception Handled By Catch Block.");
			e.printStackTrace();
		}
		finally 
		{
			System.out.println("finally Block");
		}
		
		System.out.println("Ans : " + ans);
	}
}
