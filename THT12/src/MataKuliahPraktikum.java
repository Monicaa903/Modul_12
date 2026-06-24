public class MataKuliahPraktikum extends MataKuliahTeori implements OperasiPraktikum {
    public MataKuliahPraktikum(String kode, String nama) {
        super(kode, nama);
    }

    public void alokasiAsistenLab() {
        System.out.println("Mengalokasi asisten lab untuk " + getNama());
    }

    public void cekPeralatanPraktikum() {
        System.out.println("Mengecek peralatan praktikum untuk " + getNama());
    }
}