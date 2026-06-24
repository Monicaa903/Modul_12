public interface DatabaseConnection {
    void save(String data);
    String load(String id);
}