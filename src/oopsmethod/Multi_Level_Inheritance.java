package oopsmethod;
class Dog
{
 public void dogMethod()
 {
	 System.out.println("Dog details");
 }
}

class Babydog extends Dog 
{
	public void babyMethod() 
	{
		System.out.println("Baby dog details");
	}
}

class Pup extends Babydog
{
	public void pupMethod() 
	{
		System.out.println("Pup details");
	}
}

public class Multi_Level_Inheritance 
{
	public static void main(String[] args) {
          Pup ob=new Pup();
          ob.pupMethod();
          ob.dogMethod();
          ob.babyMethod();
          }
}
