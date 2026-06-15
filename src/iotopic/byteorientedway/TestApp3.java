package iotopic.byteorientedway;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class TestApp3 
{
	public static void main(String[] args) 
	{
		try
			(
				FileInputStream  fin = new FileInputStream("C:\\Users\\Royal\\eclipse-workspace\\2025FULLDAYBATCH\\src\\iotopic\\byteorientedway\\TestApp1.java");
				
				FileOutputStream fout = new FileOutputStream("C:\\Users\\Royal\\eclipse-workspace\\2025FULLDAYBATCH\\src\\iotopic\\byteorientedway\\CloneTestApp1.java");
			) 
		{
			int temp;
			
			while((temp = fin.read()) != -1) 
			{
				System.out.print((char)temp);
				fout.write(temp);
			}
			
		} catch (Exception e) 
		{
				e.printStackTrace();
		}
	}
}
