package oopsmethod;

abstract class Car
{
	abstract public void speed();
	abstract public void milage();
	//public void wheels() {
		//System.out.println(" ")
	}
//}

class Kia extends Car
{  
	@Override
	public void speed() 
	{
		System.out.println("Kiaspeed");		
	}
	@Override
	public void milage() 
	{
		System.out.println("Kiamilage");
		
	}	
}

class Honda extends Car
{
	@Override
	public void speed() {
		System.out.println("Hondaspeed");		
	}
	@Override
	public void milage() {
		System.out.println("Hondamilage");		
	}	
}

public class AbstractPg 
{

	public static void main(String[] args) {
		Kia ob=new Kia();
		ob.milage();
		ob.speed();
		
		Honda oc=new Honda();
		oc.milage();
		oc.speed(); 
	}
}
