package lspcorrected;

public class FixedAcc implements DepositOnlyAcc {
	private double balance;
	

	public FixedAcc(double balance) {
		super();
		this.balance = 0;
	}


	@Override
	public void deposit(double amount) {
	balance=+amount;
	System.out.println("deposited amount :" +amount+ "new balance :" +balance);
	}

}
