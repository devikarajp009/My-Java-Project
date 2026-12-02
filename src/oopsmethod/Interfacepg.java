package oopsmethod;

interface BikeAcceleration
{
	public void bikAcc();	
}

interface Bike extends BikeAcceleration
{
	public void wheels();
}

class Yamaha implements Bike
{

	@Override
	public void bikAcc() 
	{
		System.out.println("Biketoride");		 
	}

	@Override
	public void wheels()
	{
		System.out.println("Wheelsontheroad");
	}
	
}
public class Interfacepg {

	public static void main(String[] args) {
		Yamaha ob=new Yamaha();
		ob.bikAcc();
		ob.wheels();
	}
}
