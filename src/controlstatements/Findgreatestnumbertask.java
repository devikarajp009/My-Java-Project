package controlstatements;

public class Findgreatestnumbertask {

	public static void main(String[] args) {
		// Find which is greatest number
		// using AND Operator
		
		int a=100, b=40, c=58;
		if(a>b && a>c) //100>40 AND 100>58
		{
			System.out.println("Print A is greater");
		}
		else if(b>a && b>c) //
		{
			System.out.println("Print b is greater");
		}
		else
		{
			System.out.println("Print c is greater");
		}
	}

}
