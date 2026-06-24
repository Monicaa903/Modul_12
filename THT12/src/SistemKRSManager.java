public class SistemKRSManager {
    private ValidatorPrasyarat validator;
    private RiwayatKRS riwayatKRS;
    private CetakDokumen cetakDokumen;
    private KalkulatorUKT kalkulatorUKT;

    public SistemKRSManager(ValidatorPrasyarat validator, RiwayatKRS riwayatKRS,
                             CetakDokumen cetakDokumen, KalkulatorUKT kalkulatorUKT) {
        this.validator = validator;
        this.riwayatKRS = riwayatKRS;
        this.cetakDokumen = cetakDokumen;
        this.kalkulatorUKT = kalkulatorUKT;
    }

    public void prosesKRS(String nimMahasiswa, String kodeMataKuliah, double baseUKT) {
        System.out.println("\n=== Proses KRS untuk " + nimMahasiswa + " ===");
        boolean valid = validator.validasi(nimMahasiswa, kodeMataKuliah);
        if (valid) {
            riwayatKRS.simpan(nimMahasiswa, kodeMataKuliah);
            double tagihanUKT = kalkulatorUKT.hitung(baseUKT);
            System.out.println("Tagihan UKT: Rp " + tagihanUKT);
            cetakDokumen.cetak(nimMahasiswa);
        }
    }
}