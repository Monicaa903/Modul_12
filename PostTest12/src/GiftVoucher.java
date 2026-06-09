public class GiftVoucher implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Menggunakan Gift Voucher untuk pembayaran senilai: " + amount);
    }
}