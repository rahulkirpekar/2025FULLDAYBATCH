package oops.classobj;

import java.util.Scanner;

public class TestApp1 
{
	public static void main(String[] args) 
	{
		Student obj1 = new Student();// obj1=Student[rno,name,std,marks] 
		Student obj2 = new Student();// obj2=Student[rno,name,std,marks]
		Student obj3 = new Student();// obj3=Student[rno,name,std,marks]
		Student obj4 = new Student();// obj4=Student[rno,name,std,marks]
		Student obj5 = new Student();// obj5=Student[rno,name,std,marks]
		
		// obj - reference variable(pointer variable---Object Address)
		// Student -- Object
		
		System.out.println("obj1 : "  +obj1);
		System.out.println("obj2 : "  +obj2);
		System.out.println("obj3 : "  +obj3);
		System.out.println("obj4 : "  +obj4);
		System.out.println("obj5 : "  +obj5);
		
		obj1.scanData();
		obj2.scanData();
		obj3.scanData();
		obj4.scanData();
		obj5.scanData();
		
		obj1.dispData();
		obj2.dispData();
		obj3.dispData();
		obj4.dispData();
		obj5.dispData();
	}
}