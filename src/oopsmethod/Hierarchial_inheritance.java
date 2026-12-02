package oopsmethod;
class Animal
{
	public void eatMethod() 
	{
		System.out.println("Eat Method");
	}
	public void SleepMethod()
	{
		System.out.println("Sleep");
	}
}

class Lion extends Animal
{
	public void lionMethod()
	{
		System.out.println("Lion properties");
	}
}

class Tiger extends Animal
{
	public void tigerMethod() 
	{
		System.out.println("Tiger method");
	}
}

public class Hierarchial_inheritance 
{

	public static void main(String[] args)
	{
		Lion ob=new Lion();
		ob.eatMethod();
		ob.lionMethod();
		
		Tiger ob1=new Tiger();
		ob1.eatMethod();
		ob1.tigerMethod();
	}
}
