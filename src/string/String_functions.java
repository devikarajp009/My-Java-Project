package string;

public class String_functions {

	public static void main(String[] args) {
		
		
		
		
		
		
		//tocharArray()
		char[] cArray=s4.toCharArray();// h e l l o
		
		//for-each loop
		for(char temp: cArray) // temp=e
		{
			System.out.println(temp);
		}
		
		// split()
		String great="Welcome to luminar";
		String[] grt=great.split(" ");
		for(String temp:grt) 
		{
			System.out.println(temp);
		}

	}

}
