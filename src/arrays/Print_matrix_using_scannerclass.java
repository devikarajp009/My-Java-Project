package arrays;

import java.util.Scanner;

public class Print_matrix_using_scannerclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Row size for matrix:");
	    int rowsize=sc.nextInt();
	    System.out.println("Enter the Column size for matrix");
	    int columnsize=sc.nextInt();
        int[][] arr =new int[rowsize] [columnsize];
        
        System.out.println("Enter the numbers:");
		for(int i=0;i<rowsize;i++) 
		{
			for(int j=0;j<columnsize;j++)
			{
				arr[i] [j]=sc.nextInt();
			}
		}
			for(int i=0;i<rowsize;i++)
			{
			    for(int j=0;j<columnsize;j++)
			    {
			     System.out.println(arr[i][j]);
			    }
			}
				
		}
	    
		

	}


