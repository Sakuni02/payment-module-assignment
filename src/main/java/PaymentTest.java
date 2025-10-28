import java.util.ArrayList;
import java.util.List;

public class PaymentTest {
    public static void main(String[] args) {
        Payment cash = new CashOnDelivery(2500,"LKR","No. 45, Colombo");
        Payment bank=new BankTransfer(10000,"LKR","People's Bank","1234567890", "REF001");
        Payment credit = new CreditCardPayment(5000,"LKR", "4111111111111111", "Sakuni", "12/27", 10000);
        Payment debit = new DebitCardPayment(3000, "LKR", "4222222222222222", "Sakuni", "11/26", 8000);

        cash.processPayment();
        System.out.println(cash.generateReceipt());

        bank.processPayment();
        System.out.println(bank.generateReceipt());

        credit.processPayment();
        System.out.println(credit.generateReceipt());

        debit.processPayment();
        System.out.println(debit.generateReceipt());

        List<Payment> payments = new ArrayList<>();
        payments.add(cash);
        payments.add(bank);
        payments.add(credit);
        payments.add(debit);

        for (Payment payment : payments) {
            payment.processPayment();
        }
    }
}
