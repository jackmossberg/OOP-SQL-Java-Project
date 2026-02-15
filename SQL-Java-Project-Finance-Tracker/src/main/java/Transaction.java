public class Transaction {
    private int id;
    private final String description;
    private final double amount;
    private final String category;
    private final boolean is_income;

    public Transaction(
            String description,
            double amount,
            String category,
            boolean is_income
    ) {
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.is_income = is_income;
    }

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public String getDescription() {return description;}
    public double getAmount() {return amount;}
    public String getCategory() {return category;}
    public boolean getIsIncome() {return is_income;}

    @Override
    public String toString() {
        String mode = is_income ? "[INCOME]" : "[EXPENSE]";
        return String.format(
                "%-4d | %-8s | %-15s | $%-8.2f | %s",
                id, mode, category, amount, description
        );
    }
}
