/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package koneksi1;
import java.sql.*;
/**
 *
 * @author ThinkPad
 */
public class koneksi1 {
  
    public static void main(String[] args) {
        koneksi1 k = new koneksi1();
        k.connect();
    }
    private Connection koneksi1;
    public Connection connect(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("berhasil konek");
        } catch (ClassNotFoundException ex) {
            System.out.println("gagal konek: " + ex);
        }

        String url = "jdbc:mysql://localhost:3307/warehouse_db";

        try {
            koneksi1 = DriverManager.getConnection(url, "root", "");
            System.out.println("Berhasil koneksi database");
        } catch (SQLException ex) {
            System.out.println("Gagal koneksi database: " + ex);
        }

        return koneksi1;
    }
}

