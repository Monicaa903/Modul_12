public class Main {
    public static void main(String[] args) {
        OrderRepository repository = new OrderRepository();
        EmailNotification email = new EmailSystem();

        PaymentMethod kartuKredit = new CreditCard();
        OrderService orderService1 = new OrderService(repository, kartuKredit, email);
        orderService1.processOrder(150000);

        System.out.println();

        PaymentMethod voucher = new GiftVoucher();
        OrderService orderService2 = new OrderService(repository, voucher, email);
        orderService2.processOrder(50000);
    }
}