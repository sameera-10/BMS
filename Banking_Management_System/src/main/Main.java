package main;

import java.util.Scanner;


import user.User;
import account.CurrentAccount;
import account.SavingAccount;
import account.Account;
import bank.Bank;

public class Main {
	
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		System.out.println("--Bank Managment System");
		
		//user Input 
		System.out.print("Enter User ID: ");
		int id = sc.nextInt();
		
		sc.nextLine();
		
		System.out.print("Enter the name: ");
		String name = sc.nextLine();
		
		//create User object 
		User user=new User(id,name);
		System.out.println("\nUser created successfully");
		user.displayUser();
		
		//Account selection
		System.out.println("\nSelect Account Type");
		System.out.println("1.Saving Account");
		System.out.println("2.Current Account");
		int type=sc.nextInt();
		
		System.out.println("Enter Account name:");
		int accNo=sc.nextInt();
		
		System.out.print("Enter Initial Balance:");
		double balance=sc.nextDouble();
		
		Account acc;
		
		if(type==1) {
			acc=new SavingAccount(accNo,balance);
		} else {
			acc=new CurrentAccount(accNo,balance);
		}
		
		Bank bank=new Bank();
		bank.start(acc);
		
	}
		

}