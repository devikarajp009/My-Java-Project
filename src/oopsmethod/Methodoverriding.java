package oopsmethod;

class Parenttt
{
     public void job()
	{
	System.out.println("Doctor");	
	}
	public void edu()
	{
		System.out.println("MD");
	}
}

class Son extends Parenttt
{

	@Override
	public void job() 
	{
		System.out.println("BankManger");
		super.job();
	}

	@Override
	public void edu()
	{
		System.out.println("B.com");
		super.edu();
	}	
}
public class Methodoverriding
{
	public static void main(String[] args) 
	{
		Son ob=new Son();
		ob.job();
		ob.edu();
	}
}
