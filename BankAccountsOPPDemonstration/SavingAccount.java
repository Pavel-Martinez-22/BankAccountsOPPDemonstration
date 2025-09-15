/*
Brief Description:  This file is a subclass of Account. It provides its own methods specific to the Savings Account.The methods in this account are set and get interest, override withdraw and override toString, and an add interest method.
 */

public class SavingAccount extends Account {

	private double interestRate;

	public SavingAccount(int id, double balance, double interestRate) {
		super(id, balance);
		this.interestRate = interestRate;
	}

	// Set Interest Rate
	public void setInterestRate(double interestRate) {
		this.interestRate = interestRate;
	}

	// Return Interest Rate
	public double getInterestRate() {
		return interestRate;
	}

	// Policy: withdraw amount must greater than and the minimum balance of the
	// account must be 500 all the time.
	@Override
	public void withdraw(double amount) {
		double updateBalance = 0.0;
		if ((amount > 0) && (getBalance() - amount >= 500)) {
			updateBalance = getBalance() - amount;
			setBalance(updateBalance);
		} else {
			System.out.println("Insufficient Funds!");
		}
	}

	// The account balance updated to current_balance * (1 + interestRate).
	public void addInterest() {
		double currentBalance = getBalance() * (1 + interestRate);
		setBalance(currentBalance);
	}

	// Override the toString method defined in the superclass
	@Override
	public String toString() {
		return "Savings Account " + "\nInterest Rate: " + getInterestRate() + "\n" + super.toString();
	}

}
