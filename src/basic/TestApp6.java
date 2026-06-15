package basic;

import java.util.Scanner;

public class TestApp6 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter No1 : ");
		int no1 = sc.nextInt();
		System.out.println("Enter No2 : ");
		int no2 = sc.nextInt();
		
		System.out.println("Enter below choice : ");
		System.out.println("1. For Addition");
		System.out.println("2. For Subtraction");
		System.out.println("3. For Multiply");
		System.out.println("4. For Division");
		
		int choice = sc.nextInt();

		int ans =  0 ;
		switch(choice) 
		{
			case 1: ans = no1+no2;
					System.out.println("Addition : " +ans);
					break;
					
			case 2: ans = no1-no2;
					System.out.println("Subtraction : " +ans);
					break;
					
			case 3: ans = no1*no2;
					System.out.println("Mutiply : " +ans);
					break;
					
			case 4: ans = no1/no2;
					System.out.println("Division : " +ans);
					break;
			default:
					System.out.println("\nInvalid Choice,\n\tPlease enter  between 1 to 4 choice");
					break;
		}
	}
}