import java.util.ArrayList;
import java.util.List;

public class PaymentTest {

    public static void main(String[] args) {
        List<Payable> payments = new ArrayList<>();

        payments.add(new CashOnDelivery(2500, "LKR"));
        payments.add(new BankTransfer(5000, "LKR", "1234567890"));
        payments.add(new CreditCardPayment(8000, "LKR", "4111111111111111", "Sakuni Sandakalmi", "12/27"));
        payments.add(new DebitCardPayment(6000, "LKR", "5555555555554444", "John Doe", "10/26"));

        System.out.println("=== Processing Payments ===");
        for (Payable p : payments) {
            if (p instanceof Payment) {
                Payment pay = (Payment) p;
                pay.processPayment();

                // Apply discount only to Discount type payments
                if (p instanceof Discount) {
                    Discount d = (Discount) p;
                    d.applyDiscount(10);
                    System.out.println("Discount Applied: Final Amount = " + d.finalAmount());
                }

                pay.generateReceipt();
                System.out.println("----------------------------------");
            }
        }

    }

}
