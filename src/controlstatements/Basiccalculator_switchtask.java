package controlstatements;

public class Basiccalculator_switchtask {

	public static void main(String[] args) {
		//Create a basic calculator using switch statement
		
		int x=3,y=4;
	    char c='*';
		switch(c)
		{
		case '+':System.out.println(x+y);
		break;
		case '-':System.out.println(x-y);
		break;
		case '*':System.out.println(x*y);
		break;
		case'/':System.out.println(x/y);
		break;
		case'%':System.out.println(x%y);
		break;
		default:System.out.println("Invalid");
	
		}
	}

}
