package oopsmethod;

public class Area_prgm_using_methods {
	
	//Area:Square=a*a , Rectangle=l*b, Triangle=0.5*b*h, Circle=3.14*r*r
	
	//Method type with return & with parameter
	
	public double areaTriangle(int a,int b)
	{
		double c=0.5*a*b;
		System.out.println("c");
		return c;
	}
	
	//Method type without return type & with parameter
	
	public void areasquare(int a,int b)
	{
		int c=a*b;
		System.out.println("c");
	}
	
	//Method type without return type & without parameter
	
	public double areacircle(int a,int b)
	{
		double c=3.14*a*b;
		System.out.println("c");
		return c;
	}
	
	//Method type with return type & without parameter
	
	public int arearectangle()
	{
	int a=34;
	int b=20;
	int c=a*b;
    System.out.println(c);
    return c;
  
	}
	
	public double areacircle()
	{
		double a=2;
		double x=3.14*a*a;
		System.out.println(a);
		return x;
		
	}

	public static void main(String[] args) {
		Area_prgm_using_methods ob1=new Area_prgm_using_methods();
		ob1.areaTriangle(10,5);
		ob1.areasquare(48, 34);
        ob1.areacircle();
        ob1.arearectangle();

	}

}
