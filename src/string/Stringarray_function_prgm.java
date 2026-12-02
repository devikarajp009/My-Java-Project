package string;

import java.util.Scanner;

public class Stringarray_function_prgm {

	public static void main(String[] args) {
		//Find the number of vowels
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the string"); // Frajki
		String s=sc.next();
		char[] c=s.toCharArray();
		int vowelCount=0;
		
		for(char temp:c)// F
		{
			if(temp=='a'|| temp=='e' || temp=='i' || temp=='o' || temp=='u')
			{
				vowelCount++;
			}
		}
		System.out.println("Total number of vowels="+vowelCount);
	}
}
