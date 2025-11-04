class CreditCardPayment extends CardPayment implements Discount{
    private double discountedAmount;

    public CreditCardPayment(double amount, String currency, String cardNumber, String cardHolder, String expiryDate) {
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
            status = "Credit Card Payment Successful";
            System.out.println("Paid " + finalAmount() + " " + currency + " via Credit Card: " + cardHolder);
        } else {
            System.out.println("Invalid Credit Card details.");
        }
    }

}