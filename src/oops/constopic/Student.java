package oops.constopic;

import java.util.Scanner;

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
	
	// Java Constructor:-
	//--------------------
	// 1. Default Constructor
	
	public Student()
	{
		System.out.println("======START : Default Constructor=========");
		System.out.println("BEFORE Constructor : " +rno + " " + name + " " +std+" " + marks);

		rno = 1;
		name = "Rahul";
		std=12;
		marks=100;

		System.out.println("AFTER Constructor : " +rno + " " + name + " " +std+" " + marks);
		System.out.println("======EXIT : Default Constructor=========");
	}
	// 2. Para + Copy Constructor
	public Student(int rno,String name,int std) 
	{
		System.out.println("======START : PARA Constructor=========");
		this.rno = rno;
		this.name = name;
		this.std = std;
		System.out.println("======EXIT : PARA Constructor=========");
	}
	
	public Student(int rno,String name,int std ,int marks) 
	{
		System.out.println("======START : PARA Constructor=========");
		this.rno = rno;
		this.name = name;
		this.std = std;
		this.marks = marks;
		System.out.println("======EXIT : PARA Constructor=========");
	}
	
	// Copy Constructor
	public Student(Student s) 
	{
		System.out.println("======START : PARA-COPY Constructor=========");
		this.rno = s.rno;
		this.name = s.name;
		this.std = s.std;
		this.marks = s.marks;
		System.out.println("======EXIT : PARA-COPY Constructor=========");
	}
	
	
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
