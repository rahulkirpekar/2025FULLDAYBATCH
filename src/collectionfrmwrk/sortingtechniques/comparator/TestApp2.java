package collectionfrmwrk.sortingtechniques.comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class TestApp2 
{
	public static void main(String[] args) 
	{
		Student s1= new Student(1, "Rahul", 10, 90);
		Student s2= new Student(2, "Ankur", 9, 100);
		Student s3= new Student(3, "Umang", 8, 80);
		Student s4= new Student(4, "Sagar", 7, 30);
		Student s5= new Student(5, "Krunal", 9, 50);
		
		ArrayList<Student> list = new ArrayList<Student>();
		
		list.add(s1);
		list.add(s2);
		list.add(s3);
		list.add(s4);
		list.add(s5);
		
		Iterator<Student> itr =	list.iterator();
		while (itr.hasNext()) 
		{
			Student s = (Student) itr.next();
			
			System.out.println(s.getRno()+" " + s.getName()+" " + s.getStd()+" " + s.getMarks());
		}
		
		System.out.println("-----------------------------");
	
		Collections.sort(list, new AscMarksWiseStudentComparator());

		System.out.println("Ascending Order MarkWise Sorting : ");
		itr =	list.iterator();
		while (itr.hasNext()) 
		{
			Student s = (Student) itr.next();
			
			System.out.println(s.getRno()+" " + s.getName()+" " + s.getStd()+" " + s.getMarks());
		}
		System.out.println("---------------------------------");
		
		Collections.sort(list, new DscMarksWiseStudentComparator());
		
		System.out.println("Descending Order MarkWise Sorting : ");
		
		itr =	list.iterator();
		while (itr.hasNext()) 
		{
			Student s = (Student) itr.next();
			
			System.out.println(s.getRno()+" " + s.getName()+" " + s.getStd()+" " + s.getMarks());
		}
		
		System.out.println("---------------------------------");
		
		Collections.sort(list, new NameWiseStudentComparator());
		
		System.out.println("Ascending Order NameWise Sorting : ");
		
		itr =	list.iterator();
		while (itr.hasNext()) 
		{
			Student s = (Student) itr.next();
			
			System.out.println(s.getRno()+" " + s.getName()+" " + s.getStd()+" " + s.getMarks());
		}
		
		
		
	}
}
