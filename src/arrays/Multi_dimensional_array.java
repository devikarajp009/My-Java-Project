package arrays;

public class Multi_dimensional_array {

	public static void main(String[] args) {
		// Program for multidimensional array
		
		
		int[][] marks=new int[3] [2];
		
		marks[0][0]=10;
		marks[0][1]=34;
		marks[1][0]=40;
		marks[1][1]=30;
		marks[2][0]=60;
		marks[2][1]=20;
		
		for(int i=0;i<3;i++) 
		{
			for(int j=0;j<2;j++)
			{
				System.out.println(marks[i][j]);
			}
				
		}
		
			
		
		
		
		

	}

}
