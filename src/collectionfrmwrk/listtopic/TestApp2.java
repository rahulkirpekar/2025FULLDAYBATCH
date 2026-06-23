package collectionfrmwrk.listtopic;

import java.util.ArrayList;
import java.util.Iterator;

public class TestApp2 
{
	public static void main(String[] args) 
	{
		ArrayList<String> mainList = new ArrayList<String>();
		
		mainList.add("rahul");//0
		mainList.add("ankur");//1
		mainList.add("kunal");//2
		
		System.out.println("MainList : ");
		Iterator<String> itr = mainList.iterator();
		
		while(itr.hasNext()) 
		{
			String name = itr.next();
			System.out.println(name);
		}
		System.out.println("---------------------------------");
		
		mainList.remove("ankur");
		
		itr = mainList.iterator();
		
		while(itr.hasNext()) 
		{
			String name = itr.next();
			System.out.println(name);
		}
		
/*		
		ArrayList<String> subList = new ArrayList<String>();
		
		subList.add("sagar");//0
		subList.add("mayur");//1
		
		
//		mainList.addAll(subList);

		mainList.addAll(1, subList);
		
		System.out.println("Updated Main List : ");
		itr = mainList.iterator();
		
		while(itr.hasNext()) 
		{
			String name = itr.next();
			System.out.println(name);
		}
		
		System.out.println("SubList :  ");
		
		itr = subList.iterator();
		
		while(itr.hasNext()) 
		{
			String name = itr.next();
			System.out.println(name);
		}
		
//		list.add(2, "Vansh");
		
//		list.set(2, "Vansh");
		
//		boolean flag = list.contains("Kunal");
		
//		System.out.println("flag : " + flag);
		
//		list.clear();
		
//		list.addFirst("Ganesh");
//		list.addLast("Swaraj");
		
		
//		int index = list.indexOf("kunal");
//		System.out.println("index : " + index);
		
//		System.out.println("list.size() : " + list.size());
		
//		itr = list.iterator();
		
//		while(itr.hasNext()) 
//		{
//			String name = itr.next();
//			System.out.println(name);
//		}		
*/	}
}
