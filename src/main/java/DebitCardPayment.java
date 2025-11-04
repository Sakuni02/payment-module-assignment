class DebitCardPayment extends CardPayment implements Discount {

    private double discountedAmount;

    public DebitCardPayment(double amount, String currency, String cardNumber, String cardHolder, String expiryDate) {
        super(amount, currency, cardNumber, cardHolder, expiryDate);
        this.discountedAmount = amount;
    }

    @Override
    public double applyDiscount(double percent) {
        discountedAmount = amount * (1 - percent / 100);
        return discountedAmount;
    }

    @Override
    public double finalAmount() {
        return discountedAmount;
    }

    @Override
    public void processPayment() {
        if (validate()) {
            status = "Debit Card Payment Successful";
            System.out.println("Paid " + finalAmount() + " " + currency + " via Debit Card: " + cardHolder);
        } else {
            System.out.println("Invalid Debit Card details.");
        }
    }

}