class ValidatorPemesanan {
    void validasiJumlah(int jumlahTiket) {
        if (jumlahTiket <= 0) {
            throw new IllegalArgumentException("Jumlah tiket pemesanan harus lebih dari 0!");
        }
    }
}