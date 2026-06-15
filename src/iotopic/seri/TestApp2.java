package iotopic.seri;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class TestApp2 
{
	public static void main(String[] args) 
	{
		
		try 
			(
				FileInputStream fin = new FileInputStream("C:\\Users\\Royal\\eclipse-workspace\\2025FULLDAYBATCH\\studentrecord.txt");
				ObjectInputStream oin = new ObjectInputStream(fin);
			)
		{
			
			Student s1 = (Student)oin.readObject();
			
			System.out.println(s1.getRno()+" " + s1.getName()+" " + s1.getStd()+" " + s1.getMarks());
			
		} catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
}
