package PFM;



class Account{
	
	
	private int balance;
	private int monthlyIncome;
	private String name;
	
	
	public Account(int balance, int monthlyIncome, String name){
		this.balance = balance;
		this.monthlyIncome = monthlyIncome;
		this.name = name;
		
	}
	
	
	
	
	
	
	public int getBalance() {
		return balance;
	}
	public int getmonthlyIncome() {
		return monthlyIncome;
	}
	public String getname() {
		return name;
	}
	
	public void printAccountStatus() {
		System.out.printf("Balance: %s Monthly income: %d ", balance, monthlyIncome);
	}
	
	
}