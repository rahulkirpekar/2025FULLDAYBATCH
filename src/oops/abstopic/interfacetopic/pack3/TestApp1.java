package oops.abstopic.interfacetopic.pack3;

import java.util.Scanner;

public class TestApp1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter below choice : ");
		System.out.println("1) For AxisBank");
		System.out.println("2) For BOB");
		System.out.println("3) For SbiBank");
		System.out.println("4) For KotakBank");
		
		int choice=  sc.nextInt();
		
		RbiBank bank = null;
		
		switch (choice) 
		{
			case 1: bank = new AxisBank();
					System.out.println("AxisBank : " + bank.getROI()+"%.");
					break;
					
			case 2: bank = new BOB();
					System.out.println("BOB : " + bank.getROI()+"%.");
					break;
					
			case 3: bank = new SbiBank();
					System.out.println("SbiBank : " + bank.getROI()+"%.");
					break;
					
			case 4: bank = new KotakBank();
					System.out.println("KotakBank : " + bank.getROI()+"%.");
					break;
		}
	}
}

