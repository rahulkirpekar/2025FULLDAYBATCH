package iotopic.byteorientedway.pack1;

import java.io.FileOutputStream;
import java.util.Scanner;
public class TestApp1 
{
	public static void main(String[] args) 
	{
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter Name : ");
		String name = sc.nextLine();// ABC
		
		// String data convert into Byte(ASCII) value		
		byte b[] = name.getBytes();// A-65,B-66,C-67
		
		// Auto Closable Resource
		try
			(
					FileOutputStream fout = new FileOutputStream("list1.txt");	
			)
		{
			fout.write(b);
			
			System.out.println("success");
		}catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
}