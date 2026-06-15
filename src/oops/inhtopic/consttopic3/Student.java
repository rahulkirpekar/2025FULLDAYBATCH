package oops.inhtopic.consttopic3;

public class Student 
{
	int rno;
	String name;
	int std;
	int marks;
	public Student() 
	{
		System.out.println("Student : Default Construtcor");
	}
	public Student(int rno, String name) 
	{
		this.rno = rno;
		this.name = name;
		System.out.println("Student : Student(int rno, String name) Construtcor");
	}
	public Student(int rno, String name, int std) 
	{
		this(rno,name);
		this.std = std;
		System.out.println("Student : Student(int rno, String name, int std) Construtcor");
	}
	public Student(int rno, String name, int std, int marks) 
	{
		this(rno,name,std);
		this.marks = marks;
		System.out.println("Student : Student(int rno, String name, int std,int marks) Construtcor");
	}
	public static void main(String[] args) 
	{
		Student s1 = new Student(1, "Rahul", 12);
		s1.dispData();
	}
	public void dispData() 
	{
		System.out.println(rno+" " + name+" " + std + " " + marks);
	}
}