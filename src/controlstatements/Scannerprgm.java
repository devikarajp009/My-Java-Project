
package controlstatements;

import java.util.Scanner;

public class Scannerprgm {

	public static void main(String[] args) {
		//Write a program for print an armstrong number
		// Scanner sc=new scanner(System.in)
		//System.out.println("")
		//String a=sc.next();
		//int a=sc.nextInt();
		//int i=135;
		//while()
			Scanner sc=new Scanner(System.in);
					System.out.println("Enter an armstrong number");
		int n=sc.nextInt();//153 153%10=3 ,15
		int temp=n; //value of n is placed in temp
		
		int sum=0;
		int rem;
		while (n>0)                 // 153>0 15>0 1>0 0>0
		{
			rem=n%10;             //153%10 =3 15%10=1 1%10=1
			sum=sum+rem*rem*rem; //0+27=27+5*5*5=152 152+1*1*1=153
			n=n/10;              //152/10=15 , 15/10 , 1/10
		}
		
		if(temp==sum)
		{
			System.out.println("Enter the armstrong number");
		}
		else
		{
			System.out.println("Note a armstrong number");
		}
					
			
		 
		}
		
			
			
	

	}

