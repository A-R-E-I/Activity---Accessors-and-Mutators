package javaPack;

import java.util.Scanner;

public class MainBank {
	
	public static void main(String[] args)
	{
		DisplayMain();
	}
	
	public static void DisplayMain()
	{
		Scanner allinput = new Scanner(System.in);
		
		BankAccount myAccount = new BankAccount();
		System.out.println("Enter name: ");
		String name = allinput.nextLine();
		
		System.out.println("Enter account amount: ");
		int money = allinput.nextInt();
		
		myAccount.setAccountHolder(name);
		myAccount.setBalance(money);
		
		System.out.println("User: " + myAccount.getAccountHolder());
		System.out.println("Balance: $" + myAccount.getBalance());
		
		System.out.println("Do you want to enter another account? (enter 1 for Yes or 2 for No): ");
		int yn = allinput.nextInt();
		redo(yn);
		
	}
	
	public static void redo(int YesNo)
	{
		switch(YesNo)
		{
			case 1:
				DisplayMain();
				break;
			
			case 2:
				System.out.println("Goodbye");
				break;
				
			default:
				System.out.println("Please enter 1 or 2");
				break;
		}	
	}
}