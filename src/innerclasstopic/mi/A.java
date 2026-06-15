package innerclasstopic.mi;

// Member Innerclass
//---------------------
// Outer Class
public class A 
{
	private int no = 1000;
	// Inner Class	
	class B
	{
		 void show() 
		 {
			 System.out.println("B--No : " + no);
		 }
	}

	public static void main(String[] args) 
	{
		A objA = new A();
		
		A.B objB = objA.new B();
		
		objB.show();
	}
}
