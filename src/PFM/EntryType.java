package PFM;

public enum EntryType {
    INCOME("incomeTable"),
    BUDGET("budgetTable"),
    EXPENSE("expenseTable");

    private final String tableName;

    EntryType(String tableName) {
        this.tableName = tableName;
    }

    public String getTableName() {
        return tableName;
    }
}

