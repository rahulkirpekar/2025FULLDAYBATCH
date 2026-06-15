package iotopic.seri;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class TestApp3 
{
	public static void main(String[] args) 
	{
		Student s[] = new Student[] 
				{
					new Student(1, "Ganesh", 10, 100),
					new Student(2, "Ankur", 12, 90),
					new Student(3, "Sagar", 11, 80)
				};
		
		try
			(
				FileOutputStream fout = new FileOutputStream("records.txt");
				ObjectOutputStream out = new ObjectOutputStream(fout);
			)
		{
			out.writeObject(s);
			
			System.out.println("success");
		}catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
}
