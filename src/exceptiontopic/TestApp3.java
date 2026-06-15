package exceptiontopic;

import java.util.Scanner;

public class TestApp3 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter No1 : ");
		int no1 = sc.nextInt();
		System.out.println("Enter No2 : ");
		int no2 = sc.nextInt();
		
		int ans =0;
		
		// Exception Handling
		try 
		{
			// raise exception java code
			ans = no1 / no2;
			
			String name = "null";
			System.out.println("name.length() : " + name.length());
			
			int a[] = new int[5];
			a[5] = 100;
		}
		catch(ArithmeticException | NullPointerException e) 
		{
			e.printStackTrace();
		}
		catch(Exception e) 
		{
			System.out.println("catch(Exception e)---catch Block Handled Exception.");
			e.printStackTrace();
		}
		System.out.println("General Statements");
	}
}