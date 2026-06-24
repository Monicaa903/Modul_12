public class MySQLConnection implements DatabaseConnection {
    public void save(String data) {
        System.out.println("[MySQL] Menyimpan data: " + data);
    }

    public String load(String id) {
        System.out.println("[MySQL] Memuat data id: " + id);
        return "data_" + id;
    }
}