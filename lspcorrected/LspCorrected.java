package lspcorrected;

import java.util.ArrayList;
import java.util.List;

public class LspCorrected {
	
	public static void main(String[] args) {
		ArrayList<WithDrawableAcc> WithDrawableAcc = new ArrayList<WithDrawableAcc>();
		WithDrawableAcc.add(new SavingsAcc(1000));
		WithDrawableAcc.add(new CurrAcc(11000));
		List<DepositOnlyAcc> DepositOnlyAcc =new ArrayList<DepositOnlyAcc>();
		DepositOnlyAcc.add(new FixedAcc(12000));
		
		BankClient client = new BankClient(WithDrawableAcc,DepositOnlyAcc );
		client.ProcessTransactions();
	}
}
