package model;

public class BlacklistedMerchantFraudCheck extends FraudCheck{
	private String[] blacklist= {"FakeStore","UnkonwnMercant123"};

	@Override
	public boolean isFraud(Transaction t) {
		// TODO Auto-generated method stub
		for(String m:blacklist) {
			if(m.equalsIgnoreCase(t.merchant)) {
				return true;
			}
		}
		return false;
	}

}
