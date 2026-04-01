public class BankAPI implements PaymentGateway{
    @Override
    public void execute(double amount) {
        System.out.println("Transaction done.");
    }
}
