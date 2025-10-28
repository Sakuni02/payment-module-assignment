public class CardPayment extends Payment {
    String cardNumber;
    String cardHolderName;
    String expiryDate;

    public CardPayment(double amount, String currency, String cardNumber, String cardHolderName, String expiryDate) {
        super(amount, currency);
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.expiryDate = expiryDate;
    }

    @Override
    public void processPayment() {
        System.out.println("Authorizing card payment for " + this.cardHolderName + " ...");
    }

    public void validateCard() {
        System.out.println("Validating card number format...");
    }
}
