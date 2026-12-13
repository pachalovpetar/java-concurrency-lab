public class Transaction {

    private final long id;
    private final double amount;
    private final String accountNumber;

    public Transaction(long id, double amount, String accountNumber) {
        this.id = id;
        this.amount = amount;
        this.accountNumber = accountNumber;
    }

    public long getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", amount=" + amount +
                ", accountNumber='" + accountNumber + '\'' +
                '}';
    }
}
