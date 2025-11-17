package model;

public class FraudEngine {
	private FraudCheck[] rules;
	
	public  FraudEngine() {
		this.rules=new FraudCheck[] {
				 new HighValueFraudCheck(),
		            new LocationMismatchFraudCheck(),
		            new BlacklistedMerchantFraudCheck(),
		            new OddTimeFraudCheck()
		};
		
	}
		
	public String evaluate(Transaction t) {
		for(FraudCheck rule:rules) {
			if(rule.isFraud(t)) {
				return rule.getClass().getSimpleName();
			}
		}
		return "SAFE";
	}
	

}
