package oopsmethod;

public class Method_Prgm {
	
	// Method type "without return type & without parameters"
	
	public void add()
	{
		int a=10;
		int b=30;
		int c=a+b;
		System.out.println(c);
	}
	
	//Method type return type & "without parameters"
	
	public int sub()
	{
	int a=20,b=20;
	int c=a-b;
	return c;
	}
	
	//Method type without return type & "with parameters"
	
	public void mul(int a,int b)
	{
		int c=a*b;
		System.out.println(c);
		
	}
	
	//Method type "with return type & with parameters"
	
	public int div(int a,int b)
	{
		int c=a/b;
		return c;
	}
	
	public static void main(String[] args) {
		Method_Prgm ob=new Method_Prgm();
		ob.add();
		int mark=ob.sub();
		System.out.println(mark);
		//System.out.println(ob.sub());
		ob.mul(30, 67);
		System.out.println(ob.div(40, 5));
		

	}

}
