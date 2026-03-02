package lspcorrected;

import java.util.List;

public class BankClient {
	private List<WithDrawableAcc> WithDrawableAccs;
	private List<DepositOnlyAcc> DepositOnlyAccs;
	public BankClient(List<lspcorrected.WithDrawableAcc> withDrawableAcc,
			List<lspcorrected.DepositOnlyAcc> depositOnlyAcc) {
		super();
		this.WithDrawableAccs = withDrawableAcc;
		this.DepositOnlyAccs = depositOnlyAcc;
	}
	public void  ProcessTransactions(){
		for(WithDrawableAcc acc :WithDrawableAccs) {
			acc.deposit(1000);
			acc.withdraw(500);
		}
		for(DepositOnlyAcc acc :DepositOnlyAccs) {
			acc.deposit(5000);
		}
		
	}

}
