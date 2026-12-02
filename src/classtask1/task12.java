package classtask1;

import java.util.Scanner;

public class task12 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int pos=0, neg=0, zero=0;
		int choice=1;
		
		while(choice ==1) {
			System.out.println("Enter a no");
			int num=sc.nextInt();
			
			if(num>0)
				pos++;
			else if (num<0)
			neg++;
			else 
				zero++;
			
			System.out.println("enter 1 to continue,0to stop:");
			choice=sc.nextInt();
		}
		
		System.out.println("positive number:"+pos);
		System.out.println("negative number:"+neg);
		System.out.println("zeros:"+zero);
			
		}
	}
