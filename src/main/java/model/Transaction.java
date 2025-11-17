package model;

public class Transaction {

	public int txId;
	public double amount;
	public String location;
	public String merchant;
	public String time;
	public Transaction(int txId, double amount, String location, String merchant, String time) {
		super();
		this.txId = txId;
		this.amount = amount;
		this.location = location;
		this.merchant = merchant;
		this.time = time;
	}
	
	
}
