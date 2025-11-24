
package kelas;
import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class Category extends koneksi {
    
    private int categoryId;
    private String categoryName;

    private final Connection cnVar;
    private PreparedStatement psVar;
    private Statement stVar;
    private ResultSet rsVar;
    private String query;

    public Category() {
        cnVar = configDB();
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public ResultSet loadData() {

        try {
            query = "SELECT * FROM category";

            stVar = cnVar.createStatement();
            rsVar = stVar.executeQuery(query);

        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
        return rsVar;
    }

    public void tambahCategory() {
        try {
            query = "INSERT INTO category VALUES (?, ?)";

            psVar = cnVar.prepareStatement(query);
            psVar.setInt(1, this.categoryId);
            psVar.setString(2, this.categoryName);
            psVar.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan");
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
    }

    public void ubahCategory() {
        try {
            query = "UPDATE category SET categoryName = ? WHERE categoryId = ?";

            psVar = cnVar.prepareStatement(query);
            psVar.setString(1, this.categoryName);
            psVar.setInt(2, this.categoryId);

            psVar.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
    }

    public void deleteCateory() {
        try {
            query = "DELETE FROM category WHERE categoryId = ?";

            psVar = cnVar.prepareStatement(query);
            psVar.setInt(1, this.categoryId);

            psVar.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
    }

    public ResultSet dataComboBox() {
        try {
            query = "SELECT categoryName FROM category";

            stVar = cnVar.createStatement();
            rsVar = stVar.executeQuery(query);
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
        return rsVar;
    }

    public ResultSet konversi() {
        try {
            query = "SELECT categoryId FROM category WHERE categoryName = ?";

            psVar = cnVar.prepareStatement(query);
            psVar.setString(1, this.categoryName);

            rsVar = psVar.executeQuery();
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
        return rsVar;
    }

    public ResultSet autoID() {
        try {
            query = "SELECT categoryId AS ID FROM category ORDER BY categoryId DESC LIMIT 1";

            stVar = cnVar.createStatement();
            rsVar = stVar.executeQuery(query);
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
        return rsVar;
    }
    
    
    
    
    
}
