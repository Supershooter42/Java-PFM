package PFM;
import java.util.Scanner;


public class UserInput {
	static Scanner scan = new Scanner(System.in);
	
	
	public static int getUserEntryChoice(){
		System.out.println("What would you like to do?");
		System.out.println("type 1 to add and entry");
		System.out.println("type 2 to delete an entry");
		System.out.println("type 3 to change an entry");
		System.out.println("type 4 to display the entries");
		System.out.println("type 5 to quit");
		return scan.nextInt();
	}
	
	public static Entry getAddEntry() {
		System.out.print("Enter Category");
		String category = scan.next();
		System.out.print("Enter amount");
		int amount = scan.nextInt();
		System.out.print("Enter days untill next payment if it is recurring otherwise 0 for no");
		int recurringDays = scan.nextInt();
		
		if (recurringDays == 0) {
			return new Entry(category, amount);
		} else {
			return new RecurringEntry(category, amount, recurringDays);
		}
	}

	public static int getDeleteEntry() {
		System.out.print("Enter Index of entry to be deleted: ");
		return scan.nextInt();
		
	}

	public static int getChangeEntryIndex() {
		System.out.print("Enter index of entry to be changed");
		return scan.nextInt();
	}
	
	public static int getUserInitialChoice() {
		System.out.println("which menu would you like?");
		System.out.println("type 1 to make an entry");
		System.out.println("type 2 to set a budget");
		return scan.nextInt();
		
	}
	
	public static int getUserBudgetChoice() {
		System.out.println("What would you like to do?");
		System.out.println("type 1 to add a category to the budget");
		System.out.println("type 2 to delete a category in the budget");
		System.out.println("type 3 to change a category in the budget");
		System.out.println("type 4 to display the budget");
		return scan.nextInt();
		
	}
	
}
