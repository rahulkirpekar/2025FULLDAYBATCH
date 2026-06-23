package collectionfrmwrk.settopic;

import java.util.Iterator;
import java.util.TreeSet;

public class TestApp3 
{
	public static void main(String[] args) 
	{
		TreeSet<String> setObj = new TreeSet<String>();
		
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