class ValidatorPenumpang {
    void validasi(String nik) {
        if (nik.length() != 16 || !nik.matches("\\d+")) {
            throw new DataPenumpangTidakValidException("NIK harus berisi 16 digit angka!");
        }
    }
}