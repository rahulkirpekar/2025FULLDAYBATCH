package oops.statictopic;

import java.util.Scanner;

public class Student 
{
	int rno;
	String name;
	int std;
	double marks;
	static String schoolName;

	// static method
	public static void setSchoolName(String schoolName) 
	{
		Student.schoolName = schoolName;
	}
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
		marks = sc.nextDouble();
	}
	public void dispData() 
	{
		System.out.println(rno + " " + name + " " + std + " " + marks + " " + schoolName);
	}
	public static void main(String[] args) 
	{
		// staticway
		//Student.schoolName = "DPS";
		
		Student.setSchoolName("DPS");
		
		Student s1 = new Student();// s1[rno name std marks]
		Student s2 = new Student();// s1[rno name std marks]			schoolName
		Student s3 = new Student();// s1[rno name std marks]
		
		s1.scanData();
		s2.scanData();
		s3.scanData();
		
		s1.dispData();
		s2.dispData();
		s3.dispData();
		
		System.out.println("------------------------------------");
		
		s1.setSchoolName("ABC");
		
		s1.dispData();
		s2.dispData();
		s3.dispData();
	}
}