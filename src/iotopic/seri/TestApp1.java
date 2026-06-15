package iotopic.seri;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class TestApp1 
{
	public static void main(String[] args) 
	{
		Student s1 = new Student(1, "Rahul", 12, 90);
		
		try
			(
				FileOutputStream fout = new FileOutputStream("studentrecord.txt");
				
				ObjectOutputStream out = new ObjectOutputStream(fout);
			)
		{
			
			out.writeObject(s1);
			
			System.out.println("Success");
			
		}catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
}
