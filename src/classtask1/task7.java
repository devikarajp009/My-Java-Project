package classtask1;

import java.util.Scanner;

public class task7 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
				
				int even=0,odd=0,num;
		
		for(int i=1;i<=5;i++);{
			num=sc.nextInt();
			
			if(num%2==0)
				even=even+num;
			else
				odd=odd+num;
		}
		System.out.println("even sum="+even);
		System.out.println("odd sum="+odd);
		}
}
