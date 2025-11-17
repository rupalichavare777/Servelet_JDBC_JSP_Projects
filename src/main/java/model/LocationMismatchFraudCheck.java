package model;

public class LocationMismatchFraudCheck extends FraudCheck{
	private String customerLocation="Mumbai";

	@Override
	public boolean isFraud(Transaction t) {
		// TODO Auto-generated method stub
		return !customerLocation.equalsIgnoreCase(t.location);
	}

}
