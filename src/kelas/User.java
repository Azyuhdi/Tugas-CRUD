
package kelas;

import java.sql.*;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class User extends koneksi {
    
    private String userName, userEmail, userPassword, userFullName;//properti yang hanya bisa di pakai dikelas ini
    private int userStatus; //properti yang hanya bisa dipakai dikelas ini
    private final Connection cn;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String query;
    
    public User(){
       this.cn = super.configDB();
    }
    
    public String getUserName(){
        return userName;
    }
    
    public void setUserName(String userName){
        this.userName = userName;
    }
    
    public String getUserEmail(){
        return userEmail;
    }
    
    public void setUserEmail(String userEmail){
        this.userEmail = userEmail;
    }
            
     public String getUserPassword(){
        return userPassword;
    }
    
    public void setUserPassword(String userPassword){
        this.userPassword = userPassword;
    } 
    
     public String getUserFullName(){
        return userFullName;
    }
    
    public void setUserFullName(String userFullName){
        this.userFullName = userFullName;
    }
    
     public int getUserStatus(){
        return userStatus;
    }
    
    public void setUserStatus(int userStatus){
        this.userStatus = userStatus;
    }
    
    
    public void tambahUser() {
        query = "INSERT INTO user VALUES (?,?,MD5 (?),?,?)";
        try {
            ps = cn.prepareStatement(query);
            ps.setString(1, this.userName);
            ps.setString(2, this.userEmail);
            ps.setString(3, this.userPassword);
            ps.setString(4, this.userFullName);
            ps.setInt(5, this.userStatus);
            ps.executeUpdate();
            ps.close();
            JOptionPane.showMessageDialog(null, "Data Berhasil Di Tambahkan");
        } catch (SQLException e) {
            System.out.println(e);
            JOptionPane.showMessageDialog(null, "Data Gagal Di Tambahkan");
        }
    }
    
    public void deleteData() {
        query = "DELETE FROM user WHERE userName=?";
        try {
            ps = cn.prepareStatement(query);
            ps.setString(1, this.userName);
            ps.executeUpdate();
            ps.close();
            JOptionPane.showMessageDialog(null, "Data Berhasil Di Hapus");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data Gagal Di Hapus");
        }
    }
    public void ubahData() {
        query = "UPDATE user SET userEmail=?, userPassword=MD5(?), userFullName=?, userStatus=? WHERE userName=?";
        try {
            ps = cn.prepareStatement(query);
            ps.setString(1, userEmail);
            ps.setString(2, userPassword);
            ps.setString(3, userFullName);
            ps.setInt(4, userStatus);
            ps.setString(5, userName);
            ps.executeUpdate();
            ps.close();
            JOptionPane.showMessageDialog(null, "Data Berhasil Di Ubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data Gagal Di Ubah");
        }
    }
    
    public ResultSet TampilUser() {
        try {
            query = "SELECT * FROM user";
            st = cn.createStatement();
            rs = st.executeQuery(query);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data Gagal Di Tampilkan");
        }
        return rs;
    }
    
    public void login() {
        query = "SELECT*FROM user WHERE userName = ? AND userPassword = MD5(?)";
        try {
            ps = cn.prepareStatement(query);
            ps.setString(1, userName);
            ps.setString(2, userPassword);

            rs = ps.executeQuery();
            if (rs.next()) {
                session.setUsername(rs.getString("userName"));
                session.setEmail(rs.getString("userEmail"));
                session.setFullname(rs.getString("userFullName"));
                session.setStatus("Active"); //status milik sesion
                
            } else {
                session.setStatus("Non Active");//status milik sesion
                JOptionPane.showMessageDialog(null, "Anda Gagal Login ");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "error : " + e.getMessage());
        }
    }
    
    public void logOut() {
        session.setUsername("");
        session.setEmail("");
        session.setFullname("");
        session.setStatus("");

    }

  
}
