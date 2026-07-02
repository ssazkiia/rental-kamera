package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Koneksi {
    private static Connection mysqlkonek;
    
    public static Connection koneksiDB() {
        if (mysqlkonek == null) {
            try {
                String DB = "jdbc:mysql://localhost:3306/latihan_matematika";
                String user = "root";
                String pass = "";
              
                DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
                mysqlkonek = DriverManager.getConnection(DB, user, pass);
                System.out.println("Koneksi Database Sukses.");
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Koneksi Gagal: " + e.getMessage());
            }
        }
        return mysqlkonek;
    }
}