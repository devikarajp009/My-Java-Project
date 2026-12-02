package oopsmethod;

class Member
{
    int age;
    String name;
    String address;
    long phoneno;
    int salary;
	public void Printdetails()
	{
		System.out.println("Enter age:"+age);	
		System.out.println("Enter name:"+name);
		System.out.println("Enter address:"+address);
		System.out.println("Enter phoneno:"+phoneno);
		System.out.println("Enter salary:"+salary);
	}	
}

class Employe1 extends Member{
	String Memberspecilization;
}

class Manger extends Member{
	String department;	
}

public class Task_hierachical 
{

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Employe1 ob=new Employe1 ();
		ob.name="yhji";
		ob.age=27;
		ob.address="office";
		ob.phoneno=765432895;
		ob.salary=8764;	
		ob.Printdetails();
		
		System.out.println(ob.Memberspecilization="testing");
		
		Manger ob1=new Manger();
		ob1.name="ujhs";
		ob1.age=21;
		ob1.address="office";
		ob1.phoneno=897653692;
		ob1.salary=6548;
		ob1.Printdetails();
		
		System.out.println(ob1.department="BA English");
	}
}

