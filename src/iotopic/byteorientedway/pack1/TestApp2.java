package iotopic.byteorientedway.pack1;

import java.io.FileInputStream;

public class TestApp2 
{
	public static void main(String[] args) 
	{
		StringBuilder sb = new StringBuilder();
		try
			(
				FileInputStream fin = new FileInputStream("C:\\Users\\Royal\\eclipse-workspace\\2025FULLDAYBATCH\\list1.txt");
			)
		{
			int temp;
			
			while(	(temp = fin.read())	 != -1 ) 
			{
				sb.append((char)temp);
			}
			
		}catch(Exception e) 
		{
			e.printStackTrace();
		}
		System.out.print("Final String : " + sb);
	}
}
