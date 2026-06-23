package collectionfrmwrk.listtopic;

import java.util.Iterator;
import java.util.Vector;

public class TestApp4 
{
	public static void main(String[] args) 
	{
		Vector<String> mainList = new Vector<String>();
		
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
