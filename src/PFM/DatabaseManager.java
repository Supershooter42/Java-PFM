package PFM;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;



public class DatabaseManager {
    public static void main(String[] args) {
        String url = "jdbc:sqlite:finance.db"; 

        try (Connection conn = DriverManager.getConnection(url)) {
            if (conn != null) {
                System.out.println("Connected to SQLite!");

                // Create a simple table
                String incomeTable = 
                			"CREATE TABLE IF NOT EXISTS incomeTable (" +
                            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                            "category TEXT NOT NULL," + 
                            "amount REAL NOT NULL," + 
                            "recurrence INTEGER NOT NULL)";
                String budgetTable = 
            			"CREATE TABLE IF NOT EXISTS budgetTable (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "category TEXT NOT NULL," + 
                        "amount REAL NOT NULL," + 
                        "recurrence INTEGER NOT NULL)";
                String expenseTable = 
            			"CREATE TABLE IF NOT EXISTS expenseTable (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "category TEXT NOT NULL," + 
                        "amount REAL NOT NULL," + 
                        "recurrence INTEGER NOT NULL)";
                
                
                Statement stmt = conn.createStatement();
                stmt.execute(incomeTable);
                stmt.execute(budgetTable);
                stmt.execute(expenseTable);
                System.out.println("Table created/exists!");
            }else {
            	System.out.print("Connection == null");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    
    public static void addEntryToTable(Entry entry, EntryType entryType) {
    	String url = "jdbc:sqlite:finance.db"; 
    	String insertIntoDatabaseString = "INSERT INTO " + entryType.getTableName() + " (category, amount, recurrence) VALUES (?,?,?)";
    	
    	
    	try (Connection conn = DriverManager.getConnection(url);
    		PreparedStatement insertIntoDatabasePStatement = conn.prepareStatement(insertIntoDatabaseString)){
    		insertIntoDatabasePStatement.setString(1, entry.getCategory());
    		insertIntoDatabasePStatement.setDouble(2, entry.getAmount());
    		if (entry instanceof RecurringEntry recurring) {
    			insertIntoDatabasePStatement.setInt(3, recurring.getDaysUntillNextPayment());
    			
            } else {
            	insertIntoDatabasePStatement.setInt(3, 0); // Or some default for non-recurring
            }
    		insertIntoDatabasePStatement.executeUpdate();
    	}catch(SQLException e){
    		e.printStackTrace();
    	}
    }
    /**
     * 
     * @param entryList the entry list to be added
     * @param entryType type of the entry list to decide what table to enter to
     */
    public static void addEntryListToTable(ArrayList<Entry> entryList, EntryType entryType) {
    	String url = "jdbc:sqlite:finance.db"; 
    	String insertIntoDatabaseString = "INSERT INTO " + entryType.getTableName() + " (category, amount, recurrence) VALUES (?,?,?)";
    	String updateIntoDatabaseString = "UPDATE " + entryType.getTableName() + " SET category = ?, amount = ?, recurrence = ? WHERE id = ?";
    	
    	
    	try (Connection conn = DriverManager.getConnection(url);
    		PreparedStatement insertIntoDatabasePStatement = conn.prepareStatement(insertIntoDatabaseString, Statement.RETURN_GENERATED_KEYS);
    			PreparedStatement UpdateIntoDatabasePStatement = conn.prepareStatement(updateIntoDatabaseString, Statement.RETURN_GENERATED_KEYS)){
    		for(Entry entry: entryList) {
    			//if that entry isnt set yet
    			if(entry.getId() == -1 ) {
		    		insertIntoDatabasePStatement.setString(1, entry.getCategory());
		    		insertIntoDatabasePStatement.setDouble(2, entry.getAmount());
		    		if (entry instanceof RecurringEntry recurring) {
		    			insertIntoDatabasePStatement.setInt(3, recurring.getDaysUntillNextPayment());
		            } else {
		            	insertIntoDatabasePStatement.setInt(3, 0); // Or some default for non-recurring
		            }
		    		insertIntoDatabasePStatement.executeUpdate();
		    		ResultSet keys = insertIntoDatabasePStatement.getGeneratedKeys();
		    		    if (keys.next()) {
		    		        entry.setId(keys.getInt(1));
		    		    }
	    		}else {
	    			UpdateIntoDatabasePStatement.setString(1, entry.getCategory());
	    			UpdateIntoDatabasePStatement.setDouble(2, entry.getAmount());
	    			if (entry instanceof RecurringEntry recurring) {
	    				UpdateIntoDatabasePStatement.setInt(3, recurring.getDaysUntillNextPayment());
		            } else {
		            	UpdateIntoDatabasePStatement.setInt(3, 0); // Or some default for non-recurring
		            }
	    			UpdateIntoDatabasePStatement.setInt(4, entry.getId());
	    			UpdateIntoDatabasePStatement.executeUpdate();
	    		}
    		}
    		
	    	}catch(SQLException e){
	    		e.printStackTrace();
	    	}
	
    	}
    public static void removeEntryFromTable(Entry entry, EntryType entryType) {
    	String url = "jdbc:sqlite:finance.db"; 
    	String tableName = entryType.getTableName();
    	
    	String removeFromDatabaseString = "DELETE FROM " + tableName + " Where id = ?";
    	try (Connection conn = DriverManager.getConnection(url);
    		PreparedStatement removeFromDatabaseStatement = conn.prepareStatement(removeFromDatabaseString)){
    		removeFromDatabaseStatement.setInt(1, entry.getId());
    		removeFromDatabaseStatement.execute();
	    	}catch(SQLException e){
	    		e.printStackTrace();
	    	}
	
    	}
    
    public static ArrayList<Entry> getEntriesFromTable(EntryType entryType){
    	String url = "jdbc:sqlite:finance.db"; 
    	ArrayList<Entry> entryList = new ArrayList<Entry>();
    	String query = "SELECT id, category, amount, recurrence FROM " + entryType.getTableName();
    	
    	try(Connection conn = DriverManager.getConnection(url);
    		Statement returnEntryListStatement = conn.createStatement();
    		ResultSet rs = returnEntryListStatement.executeQuery(query)){
    		
    		while(rs.next()) {
    			int id = rs.getInt("id");
    			String category = rs.getString("category");
    			double amount = rs.getDouble("amount");
    			int recurringDays = rs.getInt("recurrence");
    			if (recurringDays > 0) {
    				RecurringEntry entry = new RecurringEntry(id, category, amount, recurringDays);
    				entryList.add(entry);
    			}else {
    				Entry entry = new Entry(id, category, amount);
    				entryList.add(entry);
    			}
   
    		}
    		
    	}catch(SQLException e) {
    		e.printStackTrace();
    	}
    	
    	 return entryList;
    	
    }
    //TODO
    //combines entries of similar size
    private static void cleanupEntries() {
    	
    }
   
    
    
}
