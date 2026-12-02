package oopsmethod;

public class Employee {
	
	int empId;
	String empname;
	String empdesgn;
	
	public void printDetails()
	{
		System.out.println("Employee name :"+empname);
		System.out.println("EmployeeId:"+empId);
		System.out.println("Employeedesgn:"+empdesgn);
	}
	
	public static void main(String[] args) {
		// Employee with data empId, empName, empDesgn (using object class)
			
	   Employee emp1= new Employee();
	   emp1.empId=001;
	   emp1.empname="yth";
	   emp1.empdesgn="doctor";
	   emp1.printDetails();
	   
	   Employee emp2=new Employee();
	   emp2.empId=002;
	   emp2.empname="thu";
	   emp2.empdesgn="nurse";	   
	   emp2.printDetails();
	}

}
