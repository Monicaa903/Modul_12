class NotaPrinter {
    void cetakNota(String nama, Kereta kereta, int jumlah) {
        System.out.println("\n~~~ RESERVASI BERHASIL ~~~");
        System.out.println("Nama Penumpang : " + nama);
        System.out.println("Kereta         : " + kereta.getNamaKereta());
        System.out.println("Rute           : " + kereta.getRute());
        System.out.println("Jumlah Tiket   : " + jumlah);
        System.out.println("-------------------------");
    }
}