package dao;

import config.Koneksi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Produk;
import daoInterface.InProdukDAO;

public class ProdukDAO implements InProdukDAO {
    Connection koneksi;
    final String insert = "INSERT INTO tbl_produk (kd_produk, nm_produk, merek, kategori, harga, stok) VALUES (?, ?, ?, ?, ?, ?);";
    final String update = "UPDATE tbl_produk set kd_produk=?, nm_produk=?, merek=?, kategori=?, harga=?, stok=? WHERE id_produk=?;";
    final String delete = "DELETE FROM tbl_produk WHERE id_produk=?;";
    final String select = "SELECT * FROM tbl_produk;";

    public ProdukDAO() {
        koneksi = Koneksi.getKoneksi();
    }

    @Override
    public void insert(Produk p) {
        PreparedStatement statement = null;
        try {
            statement = koneksi.prepareStatement(insert);
            statement.setString(1, p.getKDProduk());
            statement.setString(2, p.getNMProduk());
            statement.setString(3, p.getMerek());
            statement.setString(4, p.getKategori());
            statement.setInt(5, p.getHarga());
            statement.setInt(6, p.getStok());
            statement.executeUpdate();
            System.out.println("Berhasil Input");
        } catch (SQLException ex) {
            System.out.println("Gagal Input ke Database : " + ex.getMessage());
        } finally {
            closeStatement(statement);
        }
    }

    @Override
    public void update(Produk p) {
        PreparedStatement statement = null;
        try {
            statement = koneksi.prepareStatement(update);
            statement.setString(1, p.getKDProduk());
            statement.setString(2, p.getNMProduk());
            statement.setString(3, p.getMerek());
            statement.setString(4, p.getKategori());
            statement.setInt(5, p.getHarga());
            statement.setInt(6, p.getStok());
            statement.setInt(7, p.getIdProduk());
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
    public List<Produk> getAll() {
        List<Produk> lp = new ArrayList<>();
        try (Statement st = koneksi.createStatement();
             ResultSet rs = st.executeQuery(select)) {
            while (rs.next()) {
                Produk p = new Produk();
                p.setIdProduk(rs.getInt("id_produk"));
                p.setKDProduk(rs.getString("kd_produk"));
                p.setNMProduk(rs.getString("nm_produk"));
                p.setMerek(rs.getString("merek"));
                p.setKategori(rs.getString("kategori"));
                p.setHarga(rs.getInt("harga"));
                p.setStok(rs.getInt("stok"));
                lp.add(p);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ProdukDAO.class.getName()).log(Level.SEVERE, "Gagal Ambil Data", ex);
        }
        return lp;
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