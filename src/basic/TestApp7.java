package basic;

import java.util.Iterator;
import java.util.Scanner;

public class TestApp7 
{
	public static void main(String[] args) 
	{
//		Scanner sc = new Scanner(System.in);
//		
//		System.out.println("Enter No : ");
//		int no = sc.nextInt();
//		
//		for (int i = 1; i <=10; i++) 
//		{
//			System.out.println(no + " * " + i + " = " + (no*i));
//		}
		
//		int i;
//		
//		i=1;
//		
//		do
//		{
//			System.out.println("I : " + i);
//			i++;
//			
//		}while(i<=5); 
		
		
		
		int no=5;
		
		for (int i = 1; i <=no; i++) 
		{
			for (int k = (no-i); k >=1; k--) 
			{
				System.out.print(" ");
			}
			for (int j = 1; j <=i; j++) 
			{
				System.out.print("* ");
			}
			System.out.println();
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}





