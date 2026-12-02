package oopsmethod;

import java.util.Scanner;

interface Bank 
{
	public void accountdetails();
	public void deposit();
	public void balance();
	public void withdraw();
}

class SouthIndian implements Bank 
{
	Scanner sc=new Scanner(System.in);
	int accntNum;
	int deposit;
	int balance=1000000;
	int withdraw;
	String bankName="SouthIndian";

	@Override
	public void accountdetails() {
		System.out.println("Enter your account details");
		accntNum=sc.nextInt();
		System.out.println("Your account details: "+accntNum+bankName+ "balance = "+balance);
		
	}

	@Override
	public void deposit() 
	{
		System.out.println("Enter the amount for deposit");
		deposit=sc.nextInt();
		balance=deposit+balance;
		System.out.println("The current balance amount is: "+balance);	
	}

	@Override
	public void balance() 
	{
		System.out.println("Enter your balance amount");
		
	}

	@Override
	public void withdraw() {
		System.out.println("Enter the withdrawal amount");
		withdraw=sc.nextInt();
		balance=deposit-withdraw;
		System.out.println("Your final balance is: "+balance);
	}
}

public class Classtaskpg {

	public static void main(String[] args) 
	{
	SouthIndian ob=new SouthIndian();
    ob.accountdetails();
	ob.balance();
	ob.deposit();
	ob.withdraw();
	}

}
