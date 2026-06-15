package iotopic.byteorientedway;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class TestApp1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Name : ");
		String name = sc.nextLine();// ABC
		
		// String Data convert into byte
		byte b[] = name.getBytes();// 65,66,67
/*
		1. Open File Connection
	
		2. Process / Operation
		
		3. File connection close
*/		
		try 
		{
			// 1. Open File Connection
			FileOutputStream fout = new FileOutputStream("fullday.txt");
		
			// 2. File Process / Operation
			fout.write(b);
			
			//3. File connection close
			fout.close();
			
			System.out.println("success");
			
		} catch (FileNotFoundException e) 
		{
			e.printStackTrace();
		} catch (IOException e) 
		{
			e.printStackTrace();
		}
	}
}
