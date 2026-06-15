package oops.abstopic.interfacetopic;

public interface A 
{
	// 1. Constant Variables--[public static final]
	int NO1 = 10;// public static final
	public int NO2 = 10;// static final
	static int NO3 = 10;// public final
	final int NO4 = 10;// public static 
	public static final int NO5 = 10;

// 2. Member Function
//--------------------
//	1. Abstract Methods [public abstract]
	void test1();// public abstract
	public void test2();// abstract
	abstract void test3();// public 
	public abstract void test4();
	
//	2. Non-Abstract Methods [static(Java-8)/default(Java-8)/private(Java-9)] 

	static void test5() 
	{
		System.out.println("A : static--test5()");
	}
	default void test6() 
	{
		System.out.println("A : default--test6()");
		test7(); 
	}
	private void test7() 
	{
		System.out.println("A : private--test7()");
	}
}
