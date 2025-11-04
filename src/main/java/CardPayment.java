public class CardPayment extends Payment {
    String cardNumber;
    String cardHolder;
    String expiryDate;

    public CardPayment(double amount, String currency, String cardNumber, String cardHolder, String expiryDate) {
        super(amount, currency);
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
        this.expiryDate = expiryDate;
    }

    @Override
    public void processPayment() {
        System.out.println("Authorizing card payment for " + this.cardHolder + " ...");
    }

    @Override
    public boolean validate() {
        if (cardNumber == null || cardNumber.isEmpty()) {
            System.out.println("Validation failed: Card number is missing.");
            return false;
        } else if (cardHolder == null || cardHolder.isEmpty()) {
            System.out.println("Validation failed: Card holder name is missing.");
            return false;
        } else if (expiryDate == null || expiryDate.isEmpty()) {
            System.out.println("Validation failed: Expiry date is missing.");
            return false;
        } else {
            System.out.println("Basic card validation successful.");
            return true;
        }
    }

}
