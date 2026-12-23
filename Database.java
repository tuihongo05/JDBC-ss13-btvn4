package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    //DRIVE
    public static final String DRIVE = "com.mysql.cj.jdbc.Driver";
    //URL
    public static final String URL = "jdbc:mysql://localhost:3306/ss13_btvn4?createDatabaseIfNotExist=true";
    // USERNAME
    public static final String USERNAME = "root";
    // PASSWORD
    public static final String PASSWORD = "12345@";

    // phương thức mở kết nối
    public static Connection openConnection() {

        // Khai bao ve drive cho chuong trinh Java
        try {
            // Neu nhu chua co thu vien cai thi se bao loi
            Class.forName(DRIVE);

            // Mo ket noi - co the xay ra loi khi usernam hoac password hoac url sai
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }
}