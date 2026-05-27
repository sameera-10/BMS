package bank;

import java.util.Scanner;
import account.Account;

public class Bank { 
	
	Scanner sc=new Scanner(System.in);
	public void start(Account acc) {
		int choice;
		do {
			System.out.println("\n---BANK MENU---");
			System.out.println("1.Deposit");
			System.out.println("2.withdraw");
			System.out.println("3.Check Balance");
			System.out.println("4.Exit");
			
			System.out.println("Enter choice:");
			choice=sc.nextInt();
			
			switch(choice) {
			case 1:
				System.out.println("Enter Amount:");
				double depositeAmount =sc.nextDouble();
				acc.deposit(depositeAmount);
				break;
			case 2:
				System.out.println("Enter Amount:");
				double withdrawAmount=sc.nextDouble();
				acc.withdraw(withdrawAmount);
				break;
			case 3:
				acc.checkBalance();
				break;
			case 4:
				System.out.println("Thank you");
				break;
			default:
				System.out.println("Invalid choice");
			}
			
		}while(choice!=4);
	}

}