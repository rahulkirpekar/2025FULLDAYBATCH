package oops.inhtopic.consttopic2;

public class B extends A
{
	int no2;
	
	public B() 
	{
		System.out.println("B : Default Constructor");
	}
	
	public B(int no1,int no2) 
	{
		super(no1);
		this.no2 = no2;
		System.out.println("B : TWO-Para Constructor");
	}
	public void dispData() 
	{
		System.out.println(no1 + " "+no2);
	}
	public static void main(String[] args) 
	{
		B obj = new B(10, 20);
		obj.dispData();
	}
}
