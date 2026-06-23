package collectionfrmwrk.maptopic;

import java.util.HashMap;
import java.util.Map;

public class TestApp1 
{
	public static void main(String[] args) 
	{
		// Entry = Key,Value
		HashMap<Integer, String> map = new HashMap<Integer, String>();
		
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
