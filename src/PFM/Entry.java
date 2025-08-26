package PFM;

public class Entry {
	
	private int id;
	private String category;
	private double amount;
	
	public Entry(int id, String category, double amount) {
		this.category = category;
		this.amount = amount;
		this.id = id;
	}
	public Entry(String category, double amount) {
		this.category = category;
		this.amount = amount;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	
	public double getAmount() {
		return amount;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getId() {
		return this.id;
	}
	public String getCategory() {
		return category;
	}
	@Override
	public String toString() {
		return "Category: " + this.category + ", Amount: " + this.amount;
	}			

}
