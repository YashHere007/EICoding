package creational.singleton;

public class DatabaseManager {
    private static DatabaseManager instance;

    private DatabaseManager() {
        System.out.println("Database connection established.");
    }

    public static synchronized DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    public void query(String sql) {
        System.out.println("Executing query: " + sql);
    }
}
