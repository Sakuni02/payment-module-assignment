public class CashOnDelivery extends Payment {

    public CashOnDelivery(double amount, String currency) {
        super(amount, currency);
    }

    @Override
    public boolean validate() {
        return amount > 0;
    }


    @Override
    public void processPayment() {
        if (validate()) {
            status = "Payment will be collected upon delivery.";
            System.out.println("Cash on Delivery confirmed for " + amount + " " + currency);
        } else {
            System.out.println("Invalid Cash on Delivery payment.");
        }
    }
}
