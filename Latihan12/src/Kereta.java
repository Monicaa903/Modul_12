class Kereta {
    String kodeKereta;
    String namaKereta;
    String rute;
    int sisaKursi;

    Kereta(String kodeKereta, String namaKereta, String rute, int sisaKursi) {
        this.kodeKereta = kodeKereta;
        this.namaKereta = namaKereta;
        this.rute = rute;
        this.sisaKursi = sisaKursi;
    }

    String getKodeKereta() {
        return kodeKereta;
    }

    String getNamaKereta() {
        return namaKereta;
    }

    String getRute() {
        return rute;
    }

    int getSisaKursi() {
        return sisaKursi;
    }

    void kurangiKursi(int jumlah) {
        this.sisaKursi -= jumlah;
    }
}