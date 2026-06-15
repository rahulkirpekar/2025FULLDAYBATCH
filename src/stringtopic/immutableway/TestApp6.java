package stringtopic.immutableway;

public class TestApp6 
{
	public static void main(String[] args) 
	{
		String value = "royal technosoft private limited";
		
		String words[] = value.split("\\s");

		System.out.println("words.length : " + words.length);
		
		for (int i = 0; i < words.length; i++) 
		{
			System.out.println("words["+i+"] : " + words[i]);	
		}
//		String value = "royal";
//		String newValue = value.repeat(15);
//		System.out.println("newValue : " + newValue);
		
//		String value = "royal technosoft private limited";

//		System.out.println("value : " + value);
//		String newValue = value.substring(6);
		
//		String newValue = value.substring(6,16);
//		System.out.println("newValue : " +newValue);
		
//		value = value.replace('a', 'o');
//		System.out.println(value);
		
//		value = value.trim();
//		System.out.println(value.length());// 5
		
//		String value = "r";
//		System.out.println("value.isBlank() : "+value.isBlank());// true
//		System.out.println("value.isEmpty() : "+value.isEmpty());// 

//		String value = "this is Java which is developed by James is Gosling";

//		System.out.println(value.indexOf("is"));
//		System.out.println(value.lastIndexOf("is"));
		
//		System.out.println(value.contains("is"));// true
//		System.out.println(value.startsWith("this"));// true
//		System.out.println(value.endsWith("Gosling"));// true
	}
}