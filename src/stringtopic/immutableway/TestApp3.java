package stringtopic.immutableway;

import java.util.Scanner;

public class TestApp3 
{
	public static void main(String[] args) 
	{
//		System.out.println("Enter Name : ");
//		String name = new Scanner(System.in).next();
		
		//             0123456789012345
		String name = "Royal Tehcnosoft";
		System.out.println("name.length() : " + name.length());
		
//		char value = name.charAt(0);
//		System.out.println("value : " + value);
		
		for (int i = 0; i < name.length(); i++) 
		{
			System.out.println("name.charAt("+i+") : " + name.charAt(i));
		}
	}
}
