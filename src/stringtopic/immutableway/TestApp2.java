package stringtopic.immutableway;

public class TestApp2 
{
	public static void main(String[] args) 
	{
//		String(Immutable way - String Constant Pool):-
//		----------------------------------------------
			String name1 = "royal";
			String name2 = "royal";
			String name3 = "technosoft";
			String name4 = name1.concat(name3);
			String name5 = name1;
			
//Object Equality:-
//-----------------

//	1. referenceBased(==)					
//	--------------------					
		System.out.println(name1==name2);// true		
		System.out.println(name1==name3);// false		
		System.out.println(name1==name4);// false		
		System.out.println(name1==name5);// true		
		System.out.println(name2==name3);// false		
		System.out.println(name2==name4);// false		
		System.out.println(name2==name5);// true		
		System.out.println(name3==name4);// false		
		System.out.println(name3==name5);// false		
		System.out.println(name4==name5);// false		
		System.out.println("-------------------------------------");
//		2. values Based(equals)                    
//		------------------------                   
		System.out.println(name1.equals(name2));// true       
		System.out.println(name1.equals(name3));// false      
		System.out.println(name1.equals(name4));// false      
		System.out.println(name1.equals(name5));// true       
		System.out.println(name2.equals(name3));// false      
		System.out.println(name2.equals(name4));// false	   
		System.out.println(name2.equals(name5));// true       
		System.out.println(name3.equals(name4));// false      
		System.out.println(name3.equals(name5));// false      
		System.out.println(name4.equals(name5));// false      
	}
}
