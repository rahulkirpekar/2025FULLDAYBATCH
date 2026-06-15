package oops.classobj;

import java.util.Scanner;

// Pure Encapsulation- [Data Security Increase]
//-------------------
// Dm's -- private
// Mf's--- public
//--------------------
public class Student 
{
	
	//  class-variable(object)
	//      |  
	// Class Properties = 1. Data Members + 2. Member Function--Optional

//	 1. Data Members / Instance Variables
	private int rno;
	private String name;
	private int std;
	private int marks;
	
	// Member Function
	public void scanData() 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Rno : ");
		rno = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Name : ");
		name = sc.nextLine();
		System.out.println("Enter Std : ");
		std = sc.nextInt();
		System.out.println("Enter Marks : ");
		marks = sc.nextInt();
	}
	public void dispData() 
	{
		System.out.println(rno + " " + name + " " +std+" " + marks);
	}
}
