public class CloudNoSQLConnection implements DatabaseConnection {
    public void save(String data) {
        System.out.println("[Cloud NoSQL] Menyimpan data: " + data);
    }

    public String load(String id) {
        System.out.println("[Cloud NoSQL] Memuat data id: " + id);
        return "cloud_data_" + id;
    }
}