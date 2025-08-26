package PFM;
import java.util.ArrayList;

public class EntryList {
	
	ArrayList<Entry> entryList = new ArrayList<Entry>();
	public EntryList() {
		
	}
	public void addEntry(Entry E) {
		entryList.add(E);
	}
	public void deleteEntry(int index) {
		entryList.remove(index);
	}
	public void changeEntry(int index, Entry E) {
		entryList.set(index, E);
	}
	public Entry getEntry(int index) {
		return entryList.get(index);
	}
	public void printEntries() {
		
		for(int i = 0; i < entryList.size(); i++) {
			Entry entry = entryList.get(i);
			System.out.printf("Entry: %d, ", i);
			System.out.println(entry);
			
		}
	}
	

}
