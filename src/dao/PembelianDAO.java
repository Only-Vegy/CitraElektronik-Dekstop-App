package dao;

import config.Koneksi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Pembelian;
import daoInterface.InPembelianDAO;

public class PembelianDAO implements InPembelianDAO { 
    Connection koneksi;
    final String insert = "INSERT INTO tbl_pembelian (nm_pembeli, kd_produk, alamat, tanggal, harga) VALUES (?, ?, ?, ?, ?);";
    final String update = "UPDATE tbl_pembelian set nm_pembeli=?, kd_produk=?, alamat=?, tanggal=?, harga=? WHERE id_pembelian=?;";
    final String delete = "DELETE FROM tbl_pembelian WHERE id_pembelian=?;";
    final String select = "SELECT * FROM tbl_pembelian;";

    public PembelianDAO() {
        koneksi = Koneksi.getKoneksi();
    }

    @Override
    public void insert(Pembelian b) {
        PreparedStatement statement = null;
        try {
            statement = koneksi.prepareStatement(insert);
            statement.setString(1, b.getNMPembeli());
            statement.setString(2, b.getKDProduk());
            statement.setString(3, b.getAlamat());
            statement.setString(4, b.getTanggal());
            statement.setInt(5, b.getHarga());
            statement.executeUpdate();
            System.out.println("Berhasil Input");
        } catch (SQLException ex) {
            System.out.println("Gagal Input ke Database : " + ex.getMessage());
        } finally {
            closeStatement(statement);
        }
    }

    @Override
    public void update(Pembelian b) {
        PreparedStatement statement = null;
        try {
            statement = koneksi.prepareStatement(update);
            statement.setString(1, b.getNMPembeli());
            statement.setString(2, b.getKDProduk());
            statement.setString(3, b.getAlamat());
            statement.setString(4, b.getTanggal());
            statement.setInt(5, b.getHarga());
            statement.setInt(6, b.getIdPembelian());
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
    public List<Pembelian> getAll() {
        List<Pembelian> lb = new ArrayList<>();
        try (Statement st = koneksi.createStatement();
             ResultSet rs = st.executeQuery(select)) {
            while (rs.next()) {
                Pembelian b = new Pembelian();
                b.setIdPembelian(rs.getInt("id_pembelian"));
                b.setNMPembeli(rs.getString("nm_pembeli"));
                b.setKDProduk(rs.getString("kd_produk"));
                b.setAlamat(rs.getString("alamat"));
                b.setTanggal(rs.getString("tanggal"));
                b.setHarga(rs.getInt("harga"));
                lb.add(b);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ProdukDAO.class.getName()).log(Level.SEVERE, "Gagal Ambil Data", ex);
        }
        return lb;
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