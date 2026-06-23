package collectionfrmwrk.queuetopic;

import java.util.PriorityQueue;

public class TestApp1 
{
	public static void main(String[] args) 
	{
		// Natural Ordering[A...Z | a....z | 0...9]
		PriorityQueue<String> queueObj = new PriorityQueue<>();
		
		queueObj.add("om");
		queueObj.add("vidhi");
		queueObj.add("purva");
		queueObj.add("harshil");
		queueObj.add("om");
		queueObj.add("vidhi");
		queueObj.add("purva");
		queueObj.add("shalin");
		queueObj.add("sahil");

		while(!queueObj.isEmpty()) 
		{
			String name = queueObj.poll(); 
			System.out.println(name );
		}
	}
}