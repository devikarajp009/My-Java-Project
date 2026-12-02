package arrays;

import java.util.Scanner;

public class Task_Marks_array_scanner_for_loop {

	public static void main(String[] args) {
		// Programming using scanner
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the array size:");
		int arraySize=sc.nextInt();
		
		int marks[]=new int[arraySize];
		System.out.println("Enter the array elements:");
		
		for(int i=0;i<arraySize;i++) {
			marks[i]=sc.nextInt();
		}

		System.out.println("Enter the numbers:");
		for(int i=0;i<arraySize;i++){
			System.out.println(marks[i]);
		}
	}
}
