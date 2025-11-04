public class BankTransfer extends Payment{
    String bankAccountNumber;

    public BankTransfer(double amount, String currency, String bankAccountNumber) {
        super(amount, currency);
        this.bankAccountNumber = bankAccountNumber;
    }

    @Override
    public boolean validate() {
        return bankAccountNumber != null && !bankAccountNumber.isEmpty();
    }

    @Override
    public void processPayment() {
       if (validate()) {
           status="Bank Transfer Successful";
           System.out.println("Transferred " + amount + " " + currency + " via Bank Account: " + bankAccountNumber);
       }else {
           System.out.println("Bank Transfer Failed: Invalid account number.");
       }
    }

}
