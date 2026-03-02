package lspcorrected;

public class CurrAcc implements WithDrawableAcc{
	private double balance;
	

	public CurrAcc(double balance) {
		super();
		this.balance = 0;
	}

	@Override
	public void deposit(double amount) {
		 balance += amount;
	        System.out.println("Deposited: " + amount + " in Current Account. New Balance: " + balance);
	    }
		

	@Override
	public void withdraw(double amount) {
		 if (balance >= amount) {
	            balance -= amount;
	            System.out.println("Withdrawn: " + amount + " from Current Account. New Balance: " + balance);
	        } else {
	            System.out.println("Insufficient funds in Current Account!");
	        }
	}

}
