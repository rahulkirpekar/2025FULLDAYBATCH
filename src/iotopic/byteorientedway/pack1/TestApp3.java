package iotopic.byteorientedway.pack1;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class TestApp3 
{
	public static void main(String[] args) 
	{
		try
			(
				FileInputStream fin = new FileInputStream("D:\\tsir\\spring\\yourTuts_3.mp4");
			
				FileOutputStream fout = new FileOutputStream("C:\\Users\\Royal\\Desktop\\dsa\\yourTuts_3.mp4");
			)
		{
			int temp;
			
			while(	(temp = fin.read()) != -1) 
			{
				System.out.print((char)temp);
				fout.write(temp);
			}

		}catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
}