import java.util.UUID;

public abstract class Payment implements Payable {
    double amount;
    String currency;
    String status;
    String referenceId;

    public Payment(double amount, String currency) {
        this.amount = amount;
        this.currency = currency;
        this.status = "PENDING";
        this.referenceId = "TXN-" + UUID.randomUUID().toString().substring(0, 6);
    }

    // Abstract method
    public abstract void processPayment();

    // Concrete method
    public void generateReceipt() {
        System.out.println("Receipt for amount " + amount + " " + currency +
                "\nStatus: " + status +
                "\nReference ID: " + referenceId);
    }

    public void markAsCompleted() {
        this.status = "COMPLETED";
        System.out.println("Payment marked as COMPLETED.");
    }

    // Implemented from Payable
    @Override
    public String getReference() {
        return this.referenceId;
    }


    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
