package banking_system;

public class BankApplication {

	public static void main(String[] args) {
		BankAccount obj=new BankAccount();
		obj.setaccountnumber(9876576995L);
		obj.setaccountHolderName("lakshman");
		obj.setbalance(50000D);
		System.out.println("Account Details");
		System.out.println("Account Number: "+obj.getaccountNumber());
		System.out.println("Account Holder Name: "+obj.getaccountHolderName());
		obj.setbalance(60000D);
		System.out.println("Account Balance: "+obj.getbalance());
		
	}

}
