package dao;

import config.Koneksi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Supplier;
import daoInterface.InSupplierDAO;

public class SupplierDAO implements InSupplierDAO {
    Connection koneksi;
    final String insert = "INSERT INTO tbl_suply (nm_suppl, no_telp, alamat) VALUES (?, ?, ?);";
    final String update = "UPDATE tbl_suply set nm_suppl=?, no_telp=?, alamat=? WHERE id_suppl=?;";
    final String delete = "DELETE FROM tbl_suply WHERE id_suppl=?;";
    final String select = "SELECT * FROM tbl_suply;";

    public SupplierDAO() {
        koneksi = Koneksi.getKoneksi();
    }

    @Override
    public void insert(Supplier s) {
        PreparedStatement statement = null;
        try {
            statement = koneksi.prepareStatement(insert);
            statement.setString(1, s.getNMSuppl());
            statement.setString(2, s.getNOTelp());
            statement.setString(3, s.getAlamat());
            statement.executeUpdate();
            System.out.println("Berhasil Input");
        } catch (SQLException ex) {
            System.out.println("Gagal Input ke Database : " + ex.getMessage());
        } finally {
            closeStatement(statement);
        }
    }

    @Override
    public void update(Supplier s) {
        PreparedStatement statement = null;
        try {
            statement = koneksi.prepareStatement(update);
            statement.setString(1, s.getNMSuppl());
            statement.setString(2, s.getNOTelp());
            statement.setString(3, s.getAlamat());
            statement.setInt(4, s.getIdSuppl());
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
    public List<Supplier> getAll() {
        List<Supplier> ls = new ArrayList<>();
        try (Statement st = koneksi.createStatement();
             ResultSet rs = st.executeQuery(select)) {
            while (rs.next()) {
                Supplier s = new Supplier();
                s.setIdSuppl(rs.getInt("id_suppl"));
                s.setNMSuppl(rs.getString("nm_suppl"));
                s.setNOTelp(rs.getString("no_telp"));
                s.setAlamat(rs.getString("alamat"));
                ls.add(s);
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