
package kelas;
import java.sql.*;
import javax.swing.JOptionPane;

public class koneksi {
    
   
    private Connection mysqlconfig;
    
    public Connection configDB(){
        
            try {
                String url  = "jdbc:mysql://localhost:3306/crudoop_202457201008";
                String user = "root";
                String pass = "";
                mysqlconfig = DriverManager.getConnection(url, user,pass);
            } catch (SQLException e){
                JOptionPane.showMessageDialog(null, "Error : " + e.getMessage());
            }
            return mysqlconfig;    
        }
        
    }

