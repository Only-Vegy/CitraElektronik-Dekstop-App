package dao;

import config.Koneksi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Admin;
import daoInterface.InAdminDAO;

public class AdminDAO implements InAdminDAO {
    Connection koneksi;
    final String insert = "INSERT INTO tbl_login (un, pw) VALUES (?, ?);";
    final String update = "UPDATE tbl_login set un=?, pw=? WHERE id_admin=?;";
    final String delete = "DELETE FROM tbl_login WHERE id_admin=?;";
    final String select = "SELECT * FROM tbl_login;";

    public AdminDAO() {
        koneksi = Koneksi.getKoneksi();
    }

    @Override
    public void insert(Admin a) {
        PreparedStatement statement = null;
        try {
            statement = koneksi.prepareStatement(insert);
            statement.setString(1, a.getUn());
            statement.setString(2, a.getPw());
            statement.executeUpdate();
            System.out.println("Berhasil Input");
        } catch (SQLException ex) {
            System.out.println("Gagal Input ke Database : " + ex.getMessage());
        } finally {
            closeStatement(statement);
        }
    }

    @Override
    public void update(Admin a) {
        PreparedStatement statement = null;
        try {
            statement = koneksi.prepareStatement(update);
            statement.setString(1, a.getUn());
            statement.setString(2, a.getPw());
            statement.setInt(3, a.getIdAdmin());
            statement.executeUpdate();
            System.out.println("Berhasil Update");
        } catch (SQLException ex) {
            System.out.println("Gagal Update ke Database : " + ex.getMessage());
        } finally {
            closeStatement(statement);
        }
    }

    @Override
    public void delete(int id) {
        PreparedStatement statement = null;
        try {
            statement = koneksi.prepareStatement(delete);
            statement.setInt(1, id);
            statement.executeUpdate();
            System.out.println("Berhasil Hapus");
        } catch (SQLException ex) {
            System.out.println("Gagal Hapus Data : " + ex.getMessage());
        } finally {
            closeStatement(statement);
        }
    }

    @Override
    // list produk
    public List<Admin> getAll() {
        List<Admin> ls = new ArrayList<>();
        try (Statement st = koneksi.createStatement();
             ResultSet rs = st.executeQuery(select)) {
            while (rs.next()) {
                Admin a = new Admin();
                a.setIdAdmin(rs.getInt("id_admin"));
                a.setUn(rs.getString("un"));
                a.setPw(rs.getString("pw"));
                ls.add(a);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ProdukDAO.class.getName()).log(Level.SEVERE, "Gagal Ambil Data", ex);
        }
        return ls;
    }

    private void closeStatement(PreparedStatement statement) {
        if (statement != null) {
            try {
                statement.close();
            } catch (SQLException ex) {
                System.out.println("Gagal Menutup Statement : " + ex.getMessage());
            }
        }
    }
}