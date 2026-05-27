package account;

public class SavingAccount extends Account {

	public SavingAccount(int accountNumber, double balance) {
		super(accountNumber, balance);
	}
	
	@Override 
	public void withdraw(double amount) {
		if(balance - amount>=500) {
			balance=balance-amount;
			System.out.println(amount+"withdraw from saving");
		} else {
			System.out.println("Minimum Balanace Required");
		}
	}

}