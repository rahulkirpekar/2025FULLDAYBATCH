package stringtopic.immutableway;

public class TestApp1 
{
	public static void main(String[] args) 
	{
		String name1 = "royal";
		String name2 = "technosoft";
		
		System.out.println(name1+"----"+name1.hashCode());

		// Immutable 
		name1 = name1.concat(name2);// royaltechnosoft
		
		System.out.println(name1+"----"+name1.hashCode());
	}
}
