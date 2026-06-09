public class Ovo implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Memanggil API OVO untuk pembayaran senilai: " + amount);
    }
}