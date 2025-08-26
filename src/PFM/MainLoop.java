package PFM;


public class MainLoop {
	private final static int Income = 1;
	private final static int Budget = 2;
	
	
	public static void main(String[] args) {
		boolean running = true;
		EntryList incomeEntryList = new EntryList();
		EntryList budgetEntryList = new EntryList();
		
		while(running) {
			int initialChoice = UserInput.getUserInitialChoice();
				switch(initialChoice) {
				case 1:
				running = GetEntry(incomeEntryList, initialChoice);	
				break;
				case 2:
				running = GetEntry(budgetEntryList, initialChoice);	
				break;
				}
		}
		
		
	}
	public static boolean GetEntry(EntryList entryList, int initialChoice) {
		int choice = UserInput.getUserEntryChoice();
		boolean running = true;
		switch(choice) {
		case 1:
			entryList.addEntry(UserInput.getAddEntry());
			printSpacer();
			break;
		case 2:
			 entryList.deleteEntry(UserInput.getDeleteEntry());
			 printSpacer();
			 break;
		case 3:
			int index = UserInput.getChangeEntryIndex();
			entryList.changeEntry(index, UserInput.getAddEntry());
			printSpacer();
			break;
		case 4:
			printSpacer();
			entryList.printEntries();
			break;
		case 5:
			running = false;
			break;
		
		
		}
		return running;
	}
	public static void printSpacer() {
	    for (int i = 0; i < 60; i++) {
	        System.out.println();
	    }
	}
	

}
