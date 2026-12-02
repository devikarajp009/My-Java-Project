package oopsmethod;

class Addition
{
	public void add()
	{
		int a=60,b=30;
		int c=a+b;
		System.out.println(c);
	}
	public int add(int a,int b) 
	{
		int c=a*b;
		System.out.println(c);
		return c;
	}
	public int add(int a, int b, int c) 
	{
		int x=a*c;
		System.out.println(x);
		return x;
	}
	public void add( double a, double b) 
	{
		double c=a*b;
		System.out.println(c);
	}
	
}
public class Methodoverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Addition ob=new Addition();
		ob.add();
		ob.add(23.8, 25.5);
		ob.add(20, 30);
		ob.add(2, 5, 8);
		System.out.println(ob);
	}

}
