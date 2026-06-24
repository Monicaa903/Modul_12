public class ValidatorPrasyarat {
    private DatabaseConnection db;

    public ValidatorPrasyarat(DatabaseConnection db) {
        this.db = db;
    }

    public boolean validasi(String nimMahasiswa, String kodeMataKuliah) {
        db.load(nimMahasiswa);
        System.out.println("Memvalidasi prasyarat mahasiswa " + nimMahasiswa
                + " untuk mata kuliah " + kodeMataKuliah);
        return true;
    }
}