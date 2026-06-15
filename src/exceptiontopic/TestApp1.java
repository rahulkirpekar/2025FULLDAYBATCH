package exceptiontopic;

import java.util.Scanner;

public class TestApp1 
{
	public static void main(String[] args) 
	{
	/*
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter No1 : ");
		int no1 = sc.nextInt();
		System.out.println("Enter No2 : ");
		int no2 = sc.nextInt();
		
		int ans =0;
		ans = no1 / no2;
		System.out.println("Ans : " + ans);
	*/
		
//		int a[] = new int[5];// a[0],a[1],a[2],a[3],a[4]
//		a[5] = 10;
		
//		String value = "royal";
//		System.out.println(value.charAt(value.length()));		
		
//		String value = null;
//		System.out.println(value.length());
		
//		String value = "abc";
//		System.out.println(value+100);// 123100
//		int no = Integer.parseInt(value);// NumberFormateException
//		System.out.println(no+123);// 223
		
		A objA = new C();
		B objB = (B)objA;// ClassCastException
	}
}