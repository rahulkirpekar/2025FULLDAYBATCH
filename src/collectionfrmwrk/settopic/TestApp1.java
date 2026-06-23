package collectionfrmwrk.settopic;

import java.util.HashSet;
import java.util.Iterator;

public class TestApp1 
{
	public static void main(String[] args) 
	{
		HashSet<String> setObj = new HashSet<String>();
		
		setObj.add("om");
		setObj.add("vidhi");
		setObj.add("purva");
		setObj.add("harshil");
		setObj.add("om");
		setObj.add("vidhi");
		setObj.add("purva");
		setObj.add("shalin");
		setObj.add("sahil");
		
		Iterator<String> itr = 	setObj.iterator();
		
		while (itr.hasNext()) 
		{
			String name = (String) itr.next();
			System.out.println(name);
		}
	}
}
