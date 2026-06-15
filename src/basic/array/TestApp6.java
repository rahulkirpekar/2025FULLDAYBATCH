package basic.array;

public class TestApp6 
{
	public static void main(String[] args) 
	{
		int a[][] = 
					{
							{1,2,3},
							{4,5,6},
							{7,8,9}
					};
		
		int rowSum = 0 , colSum = 0;
		int b[] = new int[3];
		for (int i = 0; i < a.length; i++) 
		{	
			colSum = rowSum = 0;
			for (int j = 0; j < a.length; j++) 
			{
				System.out.print(a[i][j]+"\t");				
				rowSum += a[i][j];
				colSum += a[j][i];
			}
			b[i] = colSum;
			System.out.println(" = " + rowSum);
		} 
		for (int i = 0; i < a.length; i++) 
		{	
			System.out.print("="+b[i] +"\t");
		}
	}
}