package oops.inhtopic.hinh;

import java.util.Scanner;

// Hierarchical Inheritance
public class NonTechStudent extends Student
{
	String accountSubject;
	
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
		sc.nextLine();
		System.out.println("Enter Specialized Subject : ");
		accountSubject = sc.nextLine();
	}
	public void dispData() 
	{
		System.out.println(rno + " " + name + " " + std + " " + marks+" " + accountSubject);
	}
	public static void main(String[] args) 
	{
		TechStudent s =  new TechStudent();
		
		s.scanData();
		s.dispData();
	}
}
