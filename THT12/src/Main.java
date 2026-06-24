public class Main {
    public static void main(String[] args) {
        DatabaseConnection db = new CloudNoSQLConnection();

        ValidatorPrasyarat validator = new ValidatorPrasyarat(db);
        RiwayatKRS riwayat = new RiwayatKRS(db);
        CetakDokumen cetak = new CetakKRSPDF();

        KalkulatorUKT uktMBKM = new UKTMBKM();
        SistemKRSManager managerMBKM = new SistemKRSManager(validator, riwayat, cetak, uktMBKM);
        managerMBKM.prosesKRS("105222019", "IK4001", 10_000_000);

        KalkulatorUKT uktReguler = new UKTReguler();
        SistemKRSManager managerReguler = new SistemKRSManager(validator, riwayat, cetak, uktReguler);
        managerReguler.prosesKRS("105222020", "IK4002", 10_000_000);

        MataKuliahPraktikum praktikum = new MataKuliahPraktikum("IK3010", "Praktikum Jaringan");
        praktikum.alokasiAsistenLab();
        praktikum.cekPeralatanPraktikum();

        MataKuliahKKN kkn = new MataKuliahKKN("IK4090", "Kuliah Kerja Nyata");
        kkn.koordinasiLokasi();
    }
}