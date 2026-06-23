package collectionfrmwrk.settopic;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class TestApp2 
{
	public static void main(String[] args) 
	{
		LinkedHashSet<String> setObj = new LinkedHashSet<String>();
		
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