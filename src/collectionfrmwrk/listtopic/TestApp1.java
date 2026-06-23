package collectionfrmwrk.listtopic;

import java.util.*;

public class TestApp1 
{
	public static void main(String[] args) 
	{
		// Dynamic Array
		ArrayList list = new ArrayList();

		list.add(43f);//0      float--->Float (Auto-Boxing) (primitive(int) ===> Object(Ineteger))
		list.add(54.432);//1 
		list.add(true);//2<==itr
		list.add('R');//3
		list.add("Royal");//4
		list.add(21);//5
		list.add(43f);//6
		list.add(54.432);//7
		list.add(5412L);//8
		list.add('R');//9
		list.add("Royal");//10
		
		Student s1 =new Student(1, "Ganesh", 12, 100);
		list.add(s1);//11
		
		System.out.println("list.size() : " + list.size());
//		System.out.println("list.get(0) : " + list.get(0));


		list.stream().forEach(System.out::println);
		
/*	
--------------------------------------------------------------
						
		// 4. By ListIterator Way--Traditional Way
		//------------------------------------

		ListIterator itr = list.listIterator();
		
		while(itr.hasNext()) 
		{
			Object obj = itr.next();
			
			if(obj instanceof Student) 
			{
				Student s= (Student)obj;
				System.out.println(s.getRno()+" " + s.getName()+" " + s.getStd()+" " + s.getMarks());
			}
			else 
			{
				System.out.println(obj);// UnBoxing(object ===> primitive)
			}
		}
		System.out.println("------------------------------------------------------");
		
		while(itr.hasPrevious()) 
		{
			Object obj = itr.previous();
			
			if(obj instanceof Student) 
			{
				Student s= (Student)obj;
				System.out.println(s.getRno()+" " + s.getName()+" " + s.getStd()+" " + s.getMarks());
			}
			else 
			{
				System.out.println(obj);// UnBoxing(object ===> primitive)
			}
		}

		// 3. By Iterator Way--Traditional Way
		//------------------------------------
		Iterator itr  =  list.iterator();
		
		while(itr.hasNext())
		{
			Object obj = itr.next();
			
			if(obj instanceof Student) 
			{
				Student s= (Student)obj;
				System.out.println(s.getRno()+" " + s.getName()+" " + s.getStd()+" " + s.getMarks());
			}
			else 
			{
				System.out.println(obj);// UnBoxing(object ===> primitive)
			}
		}
 	
--------------------------------------------------------------
		// 2. Advanced For Loop / Enhanced For Loop / ForEach loop
		for(Object obj : list) 
		{
			if(obj instanceof Student) 
			{
				Student s= (Student)obj;
				System.out.println(s.getRno()+" " + s.getName()+" " + s.getStd()+" " + s.getMarks());
			}
			else 
			{
				System.out.println(obj);// UnBoxing(object ===> primitive)
			}
		}
--------------------------------------------------------------		
  //1. standard for loop
	for(int i = 0 ; i < list.size() ; i++) 
	{
		Object obj = list.get(i);
		
		if(obj instanceof Student) 
		{
			Student s= (Student)obj;
			System.out.println(s.getRno()+" " + s.getName()+" " + s.getStd()+" " + s.getMarks());
		}else 
		{
			System.out.println(obj);// UnBoxing(object ===> primitive)
		}
	}	
 */
		
		
		
		
	}
}





