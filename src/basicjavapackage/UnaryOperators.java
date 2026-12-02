package basicjavapackage;

public class UnaryOperators {

	public static void main(String[] args) {
		//Unary Operators (++,--)
		
		int x=5;
		System.out.println(x++);//post increment
		System.out.println(x);
		
		System.out.println(x--);//post decrement
		System.out.println(x);
		
		System.out.println(++x);//pre-increment 
		System.out.println(x);//6
		
		System.out.println(--x);// pre-decrement 
	     System.out.println(x); //5

	}

}
