package oops.classobj;

public class TestApp2 
{
	public static void main(String[] args) 
	{
		Student s[] = new Student[5];
		
		System.out.println("s array Object : " + s);
		
		System.out.println("s[0] : " + s[0]);
		System.out.println("s[1] : " + s[1]);
		System.out.println("s[2] : " + s[2]);
		System.out.println("s[3] : " + s[3]);
		System.out.println("s[4] : " + s[4]);

		for (int i = 0; i < s.length; i++) 
		{
			s[i] = new Student();
			s[i].scanData();
		}
		for (int i = 0; i < s.length; i++) 
		{
			s[i].dispData();
		}	
	}
}
