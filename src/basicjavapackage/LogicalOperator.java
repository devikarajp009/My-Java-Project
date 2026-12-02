package basicjavapackage;

public class LogicalOperator {

	public static void main(String[] args) {
		// Logical Operators 
		//A    B    A&&B   A||B    !A      !B
		//1    1     1      1       0       0
		//1    0     0      1       0       0
		//0    1     0      1       1       0
		//0    0     0      0       1       1 
		
		String userName="Abc";
		String password="Abc123";
		
		System.out.println(userName=="Abcd" && password=="Abc123");
		System.out.println(userName=="Abcd" || password=="Abc123");
		System.out.println(!(userName=="Abcd"));
		System.out.println(!(password=="Abc123"));
		
		

	}

}
