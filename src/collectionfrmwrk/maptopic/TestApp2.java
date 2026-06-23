package collectionfrmwrk.maptopic;

import java.util.LinkedHashMap;
import java.util.Map;

public class TestApp2 
{
	public static void main(String[] args) 
	{
		// Entry = Key,Value
		LinkedHashMap<Integer, String> map = new LinkedHashMap<Integer, String>();
		
		map.put(11, "Ganesh");// Entry = Key,Value
		map.put(1, "Ankur");
		map.put(9, "Ramesh");
		map.put(5, "Om");
		map.put(4, "Kunal");
		
		for(Map.Entry<Integer, String>  e :	map.entrySet()) 
		{
			System.out.println(e.getKey()+" " + e.getValue());
		}
	}
}
