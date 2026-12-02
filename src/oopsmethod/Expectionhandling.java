package oopsmethod;

public class Expectionhandling {

	public static void main(String[] args) 
	{
		try {
			int a=70,b=0;
			int c=a/b;
			System.out.println("c");
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		System.out.println("Hai");
		try {
			String s=null;
			int slength=s.length();
			System.out.println(slength);
		}
		catch(NullPointerException e1) 
		{
			System.out.println("hi");
		}
	}
}
