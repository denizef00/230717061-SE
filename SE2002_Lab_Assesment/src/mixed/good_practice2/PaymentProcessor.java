public class PaymentProcessor {
    private final PaymentGateway paymentGateway;
    private final Logger logger;


    public PaymentProcessor(PaymentGateway paymentGateway, Logger logger) {
        this.paymentGateway = paymentGateway;
        this.logger = logger;
    }

    public void pay(double amount) {

        paymentGateway.execute(amount);

        logger.log("Payment of " + amount + " processed successfully.");
    }
}
