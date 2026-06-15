package basic.array;

import java.util.Scanner;

public class TestApp5 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int a[] = new int[10];
		
		for (int i = 0; i < a.length; i++) 
		{
			System.out.println("Enter A["+i+"] : " );
			a[i] = sc.nextInt();
		}
		
		System.out.println("Enter Search Value : ");
		int searchValue = sc.nextInt();
		
		boolean flag = true;
		
		for (int i = 0; i < a.length; i++) 
		{
			if(searchValue == a[i]) 
			{
				System.out.println(searchValue + " value found at A["+i+"].");
				flag = false;
			}
		} 
		if (flag) 
		{
			System.out.println(searchValue+" not found in Array.");
		}
	}
}