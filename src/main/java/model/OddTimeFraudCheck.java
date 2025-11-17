package model;

public class OddTimeFraudCheck extends FraudCheck{

	@Override
	public boolean isFraud(Transaction t) {
		// TODO Auto-generated method stub
		int hour=Integer.parseInt(t.time.split(":")[0]);
		return hour>=23||hour<=3;
	}

}
