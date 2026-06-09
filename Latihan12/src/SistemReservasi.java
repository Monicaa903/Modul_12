import java.util.ArrayList;
import java.util.List;

class SistemReservasi {
    List<Kereta> daftarKereta;
    ValidatorPenumpang validatorPenumpang;
    ValidatorPemesanan validatorPemesanan;
    NotaPrinter notaPrinter;

    SistemReservasi() {
        daftarKereta = new ArrayList<>();
        daftarKereta.add(new Kereta("K01", "Argo Bromo", "JKT - SBY", 50));
        daftarKereta.add(new Kereta("K02", "Parahyangan", "JKT - BDG", 15));
        validatorPenumpang = new ValidatorPenumpang();
        validatorPemesanan = new ValidatorPemesanan();
        notaPrinter = new NotaPrinter();
    }

    List<Kereta> getDaftarKereta() {
        return daftarKereta;
    }

    void pesanTiket(String kodeKereta, String nik, String namaPenumpang, int jumlahTiket) 
            throws RuteTidakDitemukanException, TiketHabisException {
        
        validatorPenumpang.validasi(nik);
        validatorPemesanan.validasiJumlah(jumlahTiket);

        Kereta keretaDitemukan = null;
        for (Kereta k : daftarKereta) {
            if (k.getKodeKereta().equalsIgnoreCase(kodeKereta)) {
                keretaDitemukan = k;
                break;
            }
        }

        if (keretaDitemukan == null) {
            throw new RuteTidakDitemukanException("Kereta dengan kode " + kodeKereta + " tidak ditemukan!");
        }

        if (jumlahTiket > keretaDitemukan.getSisaKursi()) {
            throw new TiketHabisException("Sisa kursi tidak mencukupi!", keretaDitemukan.getNamaKereta(), keretaDitemukan.getSisaKursi());
        }

        keretaDitemukan.kurangiKursi(jumlahTiket);
        notaPrinter.cetakNota(namaPenumpang, keretaDitemukan, jumlahTiket);
    }
}