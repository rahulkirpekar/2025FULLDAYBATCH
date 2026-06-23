package collectionfrmwrk.listtopic;

import java.util.Iterator;
import java.util.LinkedList;

public class TestApp3 
{
	public static void main(String[] args) 
	{
		LinkedList<String> mainList = new LinkedList<String>();
		
		mainList.add("rahul");//0
		mainList.add("ankur");//1
		mainList.add("sagar");//2
		mainList.add("mayur");//3
		
		Iterator<String> itr = mainList.iterator();
		
		while(itr.hasNext()) 
		{
			String name = itr.next();
			System.out.println(name);
		}
		
		
	}
}
