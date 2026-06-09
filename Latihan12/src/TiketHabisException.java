class TiketHabisException extends Exception {
    String namaKereta;
    int sisaKursi;

    TiketHabisException(String pesan, String namaKereta, int sisaKursi) {
        super(pesan);
        this.namaKereta = namaKereta;
        this.sisaKursi = sisaKursi;
    }

    String getNamaKereta() {
        return namaKereta;
    }

    int getSisaKursi() {
        return sisaKursi;
    }
}