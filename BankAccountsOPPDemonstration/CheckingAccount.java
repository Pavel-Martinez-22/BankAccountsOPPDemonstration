/*
Brief Description:  This file is a subclass of Account. It provides its own methods specific to the Checking Account.The methods in this file are override withdraw and override toString.
 */

public class CheckingAccount extends Account {

	public CheckingAccount(int id, double balance) {
		super(id, balance);
	}

	// Policy: withdraw amount must greater than 0 and less than or equal to current
	// account balance
	@Override
	public void withdraw(double amount) {
		double updateBalance = 0.0;
		if ((amount > 0) && (amount <= getBalance())) {
			updateBalance = getBalance() - amount;
			setBalance(updateBalance);
		} else {
			System.out.println("Insufficient Funds!");
		}
	}

	// Override the toString method defined in the superclass
	@Override
	public String toString() {
		return "Checking Account \n" + super.toString();
	}
}
