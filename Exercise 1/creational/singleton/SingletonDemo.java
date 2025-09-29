package creational.singleton;

public class SingletonDemo {
    public static void main(String[] args) {
        DatabaseManager db1 = DatabaseManager.getInstance();
        db1.query("SELECT * FROM Users");

        DatabaseManager db2 = DatabaseManager.getInstance();
        db2.query("SELECT * FROM Products");

        System.out.println(db1 == db2); // true
    }
}
