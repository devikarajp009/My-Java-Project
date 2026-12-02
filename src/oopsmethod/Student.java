package oopsmethod;

public class Student {
   //variables should be start with camel case
	
	int studentId;
	String studentname;
	String studentQualification;
	 
	//parameterized construction to pass the values
	
	public Student(int studentId, String studentname, String studentQualification)
	{
		this.studentId = studentId;
		this.studentname = studentname;
		this.studentQualification= studentQualification;	
	}
     
	//to displaying the details
	
	public void displayDetails()
	{
		System.out.println("studentId :"+studentId);
		System.out.println("studentname :"+studentname);
		System.out.println("studentQualification:"+studentQualification);
	}
	
	//to entering the student data
	
	public static void main(String[] args) 
	{
		Student student1=new Student(001,"thumbi","bcom");
		Student student2=new Student(002,"reena","Btech");
		Student student3=new Student(003,"Geethu","Bca");
		
	//to call the output values	
		 
		student1.displayDetails();
		student2.displayDetails();
		student3.displayDetails();
		

	}

}
