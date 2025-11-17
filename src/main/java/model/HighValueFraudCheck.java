package model;

public class HighValueFraudCheck extends FraudCheck{

	@Override
	public boolean isFraud(Transaction t) {
		// TODO Auto-generated method stub
		return t.amount>10000;
	}

}
