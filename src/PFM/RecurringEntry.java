package PFM;

public class RecurringEntry extends Entry{
	private int recurringDays;
	
	
	

	public RecurringEntry(int id, String category, double amount, int daysUntillNextPayment ) {
		super(id, category, amount);
		this.recurringDays = daysUntillNextPayment;
	}
	public RecurringEntry( String category, double amount, int daysUntillNextPayment ) {
		super(category, amount);
		this.recurringDays = daysUntillNextPayment;
	}
	
	public int getDaysUntillNextPayment() {
		return recurringDays;
	}
	public void getRecurringDays(int frequencyInDays) {
		this.recurringDays = frequencyInDays;
	}
	
	@Override
	public String toString() {
		return super.toString() + ", Frequency(days): " + this.recurringDays;
	}	

}
