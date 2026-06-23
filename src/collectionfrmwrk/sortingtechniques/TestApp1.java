package collectionfrmwrk.sortingtechniques;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class TestApp1 
{
	public static void main(String[] args) 
	{
		// Data = primitive | String
		ArrayList<Integer> list = new ArrayList<>();
		
		list.add(10);
		list.add(9);
		list.add(8);
		list.add(5);
		list.add(2);
		list.add(1);
		
		Iterator<Integer> itr =	list.iterator();
		while (itr.hasNext()) 
		{
			Integer value = (Integer) itr.next();
			System.out.println(value);
		}
		
		System.out.println("-----------------------------");
		
		Collections.sort(list);
		
		itr =	list.iterator();
		while (itr.hasNext()) 
		{
			Integer value = (Integer) itr.next();
			System.out.println(value);
		}
	}
}
