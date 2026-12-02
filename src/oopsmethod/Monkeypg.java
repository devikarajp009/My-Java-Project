package oopsmethod;
// create a class monkey with jump and bite methods.
//Create another class human with speak method which inherits the monkey class and 
//extends basic animal class with eat and sleep methods.


class BasicAnimal{
	public void eat()
	{
		System.out.println("eatMethod");
	}
	public void sleep()
	{
		System.out.println("sleepMethod");
	}	
}

class Monkey extends BasicAnimal{
	public void jump() {
		System.out.println("JumpMethod");
	}
	public void bite() {
		System.out.println("BiteMethod");
	}
}	

class human extends Monkey{
		public void speak() 
		{
			System.out.println("humanDetails");
		}
	}
	 
public class Monkeypg {
	public static void main(String[] args) {
		human ob=new human();
		ob.speak();
		ob.jump();
		ob.bite();
		ob.eat();
		ob.sleep();

	}

}
