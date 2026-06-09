public class CreditCard implements PaymentMethod, Refundable {
    public void pay(double amount) {
        System.out.println("Mengeksekusi API Bank untuk pembayaran senilai: " + amount);
    }

    public void refund(double amount) {
        System.out.println("Melakukan refund ke kartu kredit senilai: " + amount);
    }
}