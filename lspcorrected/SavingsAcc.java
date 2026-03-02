package lspcorrected;

public class SavingsAcc implements WithDrawableAcc{
	private double balance;
	
	public SavingsAcc(double balance) {
		super();
		this.balance = 0;
	}

	@Override
	public void deposit(double amount) {
		balance+=amount;
		System.out.println("amount deposited" +amount +"in savings : new balance" + balance );
		
	}

	@Override
	public void withdraw(double amount) {
		if(balance >= amount) {
			balance-=amount;
			System.out.println("amount withdraw " + amount + "in savings acc :  new balance " + balance);
		}else {
			System.out.println("insufficient balance");
		}
		
	}

}
