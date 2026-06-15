package stringtopic.immutableway;

public class TestApp5 
{
	public static void main(String[] args) 
	{
		String name1 = "royal";	
		String name2 = "ankur";
		
//		if (name1.equals(name2)) 
//		if (name1.equalsIgnoreCase(name2)) 
			
//		if (name1.compareTo(name2) == 0) 
		if (name1.compareToIgnoreCase(name2) == 0) 
		{
			System.out.println("Both Names are same");
		} else 
		{
			System.out.println("Both Names are not same");
		}
		
//		String name = "Royal Tehcnosoft";
//		name = name.toLowerCase();
//		System.out.println("Lowercase : " + name);
//		name = name.toUpperCase();
//		System.out.println("Uppercase : " + name);
	}
}
