public class OrderService {
    OrderRepository repository;
    PaymentMethod paymentMethod;
    EmailNotification emailNotification;

    public OrderService(OrderRepository repository, PaymentMethod paymentMethod, EmailNotification emailNotification) {
        this.repository = repository;
        this.paymentMethod = paymentMethod;
        this.emailNotification = emailNotification;
    }

    public void processOrder(double amount) {
        repository.saveOrder();
        paymentMethod.pay(amount);
        emailNotification.sendEmail();
    }
}