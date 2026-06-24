public class RiwayatKRS {
    private DatabaseConnection db;

    public RiwayatKRS(DatabaseConnection db) {
        this.db = db;
    }

    public void simpan(String nimMahasiswa, String kodeMataKuliah) {
        db.save("KRS|" + nimMahasiswa + "|" + kodeMataKuliah);
        System.out.println("Riwayat KRS mahasiswa " + nimMahasiswa + " berhasil disimpan.");
    }
}