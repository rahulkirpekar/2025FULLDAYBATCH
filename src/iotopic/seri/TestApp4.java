package iotopic.seri;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class TestApp4 
{
	public static void main(String[] args) 
	{
		try
			(
				FileInputStream fin = new FileInputStream("C:\\Users\\Royal\\eclipse-workspace\\2025FULLDAYBATCH\\records.txt");
				ObjectInputStream oin = new ObjectInputStream(fin);
			)
		{
			Student s[] = (Student[])oin.readObject();
			
			for (int i = 0; i < s.length; i++) 
			{
				s[i].dispData();
			}
		}
		catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
}