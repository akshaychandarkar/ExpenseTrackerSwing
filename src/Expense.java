public class Expense {
    private String name;
    private double amount;
    private String date;
    private String description;

    public Expense(String name, double amount, String date, String description) {
        this.name = name;
        this.amount = amount;
        this.date = date;
        this.description = description;
    }

    public String getName() { return name; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }
    public String getDescription() { return description; }

    public void setName(String name) { this.name = name; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setDate(String date) { this.date = date; }
    public void setDescription(String description) { this.description = description; }
}