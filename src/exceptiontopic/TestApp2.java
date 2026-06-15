package exceptiontopic;

import java.util.Scanner;

public class TestApp2 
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
			
		}
		catch(NullPointerException e) 
		{
			System.out.println("Exception Handled By Catch Block.");
			e.printStackTrace();
		}
		System.out.println("Ans : " + ans);
	}
}