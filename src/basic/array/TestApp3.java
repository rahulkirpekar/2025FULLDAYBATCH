package basic.array;

import java.util.Scanner;

public class TestApp3 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		// 2' D Array Decalration
		int a1[][] = new int[3][5];
		
		for (int i = 0; i < a1.length; i++) 
		{
			for (int j = 0; j < a1[i].length; j++) 
			{
				System.out.println("Enter A["+i+"]["+j+"] : ");
				a1[i][j] = sc.nextInt();
			}
		}

		for (int i = 0; i < a1.length; i++) 
		{
			for (int j = 0; j < a1[i].length; j++) 
			{
				System.out.println("A["+i+"]["+j+"] : " + a1[i][j]);
			}
		}
/*		
		int[][] a2 = new int[3][5];
		
		int [][]a3 = new int[3][5];
		
		int [][] a4 = new int[3][5];
		
		int []a5[] = new int[3][5];

		int a6[][] = null;
		a6 = new int[3][5];

		// Array Declaration With Initialisation
		int a7[][] 
				  = {
						  {1,2,3,4,5}, 	
						  {1,2,3,4,5}, 	
						  {1,2,3,4,5}, 	
					};

		int a8[][] = new int[][] 
					{
						  {1,2,3,4,5}, 	
						  {1,2,3,4,5}, 	
						  {1,2,3,4,5}, 	
					};
*/
	}
}
