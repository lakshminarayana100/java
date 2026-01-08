package banking_system;

public class BankAccount {
	long accountNumber;
	String accountHolderName;
	double balance;
	
	public long getaccountNumber() {
		return accountNumber;
	}
	public String getaccountHolderName() {
		return accountHolderName;
	}
	public double getbalance() {
		return balance;
	}
	public void setaccountnumber(long Number) {
		accountNumber=Number;
	}
	public void setaccountHolderName( String Name) {
		accountHolderName=Name;
	}
	public void setbalance(double b) {
		balance=b;
	}
}
