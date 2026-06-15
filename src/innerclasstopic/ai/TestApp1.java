package innerclasstopic.ai;

public class TestApp1 
{
	public static void main(String[] args) 
	{
//		B obj = new B();
//		obj.test1();
		
		// Anonymous Innerclass
		//----------------------
		 A obj = new A() 
		 {
			 @Override
			public void test1() 
			{
				 System.out.println("Testing method");
			}
		 };
		
		 obj.test1();
	}
}
