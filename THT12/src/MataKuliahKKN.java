public class MataKuliahKKN extends MataKuliahTeori {
    public MataKuliahKKN(String kode, String nama) {
        super(kode, nama);
    }

    public void koordinasiLokasi() {
        System.out.println("Mengkoordinasi lokasi KKN untuk " + getNama());
    }
}