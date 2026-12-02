package oopsmethod;

//Single level inheritance

class Parent{
	int age;
	
	public void famName()
	{
		System.out.println("Family Name");
	}		
}
    // Calling the behavior of parent class to child class
class Child extends Parent
    {
	public void insta()
	{
		System.out.println("insta profile");
	}
    }
 public class Inheritancepg {
    	 
     public static void main(String[] args) {
    	 //create object
    	 Child ob= new Child();
    	 
    	 //Calling methods
    	 ob.insta();
    	 ob.famName();   
     }
     }
