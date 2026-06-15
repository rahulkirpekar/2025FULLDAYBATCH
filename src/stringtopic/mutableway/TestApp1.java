package stringtopic.mutableway;

public class TestApp1 
{
	public static void main(String[] args) 
	{
		// MutableWay -- StringBuilder / StringBuffer
		
//		StringBuilder sb = new StringBuilder("Java is Programming");
		StringBuffer sb = new StringBuffer("Java is Programming");
		
		System.out.println(sb +"---"+sb.hashCode());

		sb.append(" Language");
		
		System.out.println(sb +"---"+sb.hashCode());
	}
}
