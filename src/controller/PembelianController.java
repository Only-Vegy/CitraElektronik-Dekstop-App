package controller;

import dao.PembelianDAO;
import dao.ProdukDAO;
import model.Produk;
import java.util.List;
import javax.swing.JOptionPane;
import model.Pembelian;
import model.TabelModelPembelian;
import view.PembelianForm;

public class PembelianController {
    private PembelianForm form;
    private PembelianDAO dao;
    private ProdukDAO pDao;
    private List<Pembelian> list;
    
    public PembelianController(PembelianForm form){
        this.form = form;
        dao = new PembelianDAO();
        pDao = new ProdukDAO();
        list = dao.getAll();
    }
    
    // cmb box otomatis
    public void isiComboProduk() {
        try {
            // bersihkan isi combo box bawaan
            form.getCmbKDProduk().removeAllItems();
            
            // item kosong di baris pertama sebagai default
            form.getCmbKDProduk().addItem("-- Pilih Kode Produk --");
            
            // ambil data produk terbaru dari database lewat ProdukDAO
            List<Produk> listProduk = pDao.getAll(); 
            
            // sortir
            listProduk.sort((p1, p2) -> p1.getKDProduk().compareToIgnoreCase(p2.getKDProduk()));
            
            // looping otomatis memasukkan semua kode produk ke combo box
            for (Produk p : listProduk) {
                form.getCmbKDProduk().addItem(p.getKDProduk());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal memuat daftar produk: " + e.getMessage());
        }
    }
    
    // ambil harga otomatis
    public void tampilkanHargaProduk() {
        // cek item yang dipilih
        if (form.getCmbKDProduk().getSelectedItem() != null) {
            String kodeDipilih = form.getCmbKDProduk().getSelectedItem().toString();
            
            if (kodeDipilih.equals("-- Pilih Kode Produk --")) {
                form.getTxtHarga().setText(""); // harga kosong jika belum memilih produk
                return;
            }
            
            // cari kecocokan harga ke database lewat list produk terbaru
            List<Produk> listProduk = pDao.getAll(); 
            for (Produk p : listProduk) {
                if (p.getKDProduk().equals(kodeDipilih)) {
                    // set angkanya langsung ke JTextField Harga
                    form.getTxtHarga().setText(String.valueOf(p.getHarga()));
                    break; 
                }
            }
        }
    }
    
    public void reset(){
        form.getTxtNMPembeli().setText("");
        form.getCmbKDProduk().setSelectedIndex(0);
        form.getTxtAlamat().setText("");
        form.getTxtHarga().setText("");
        
        java.util.Date dateSekarang = new java.util.Date();
        // Menggunakan format tahun-bulan-hari (yyyy-MM-dd) agar sesuai dengan tipe DATE di database MySQL
        java.text.SimpleDateFormat formatTanggal = new java.text.SimpleDateFormat("yyyy-MM-dd");
        String tanggalHariIni = formatTanggal.format(dateSekarang);
        form.getTxtTanggal().setText(tanggalHariIni);
    }
    
    public void isiTable(){
        list = dao.getAll();
        TabelModelPembelian table = new TabelModelPembelian(list);
        form.getTblPembelian().setModel(table);
    }
    
    public void insert(){
        String kodeSelected = form.getCmbKDProduk().getSelectedItem().toString();
        if (kodeSelected.equals("-- Pilih Kode Produk --") || kodeSelected.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Pilih Kode Produk terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try{
            Pembelian b = new Pembelian();
            b.setNMPembeli(form.getTxtNMPembeli().getText());
            b.setKDProduk(form.getCmbKDProduk().getSelectedItem().toString());
            b.setAlamat(form.getTxtAlamat().getText());
            b.setHarga(Integer.parseInt(form.getTxtHarga().getText()));
            b.setTanggal(form.getTxtTanggal().getText());
            
            dao.insert(b);
            JOptionPane.showMessageDialog(null, "Insert data berhasil!");
            isiTable();
            reset();
        }
        catch (Exception e){
            JOptionPane.showMessageDialog(null, "Insert data gagal: " + e.getMessage());
        }
    }
    
    public void update(){
        int row = form.getTblPembelian().getSelectedRow();
    
        if (row != -1){
            String kodeSelected = form.getCmbKDProduk().getSelectedItem().toString();
            if (kodeSelected.equals("-- Pilih Kode Produk --") || kodeSelected.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Pilih Kode Produk terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try{
                Pembelian b = new Pembelian();
                b.setIdPembelian(list.get(row).getIdPembelian());
                b.setNMPembeli(form.getTxtNMPembeli().getText());
                b.setKDProduk(form.getCmbKDProduk().getSelectedItem().toString());
                b.setAlamat(form.getTxtAlamat().getText());
                b.setHarga(Integer.parseInt(form.getTxtHarga().getText()));
                b.setTanggal(form.getTxtTanggal().getText());
                
                dao.update(b);
                JOptionPane.showMessageDialog(null, "Update data berhasil");
                isiTable();
                reset();
            }
            catch (Exception e){
                JOptionPane.showMessageDialog(null, "Update data gagal: " + e.getMessage());
            }
        }
        else{
            JOptionPane.showMessageDialog(null, "Pilih baris di tabel terlebih dahulu!");
        }
    }
    
    public void delete(){
        int row = form.getTblPembelian().getSelectedRow();
        
        if (row != -1){
            try{
                int id = list.get(row).getIdPembelian();
                int confirm = JOptionPane.showConfirmDialog(null,"Yakin inggin menghapus data ini?", "Komfirmasi", JOptionPane.YES_NO_OPTION);
                
                if(confirm == JOptionPane.YES_OPTION){
                    dao.delete(id);
                    JOptionPane.showMessageDialog(null, "Delete data berhasil");
                    isiTable();
                    reset();
                }
            }   
            catch (Exception e){
                JOptionPane.showMessageDialog(null, "Delete data gagal: " + e.getMessage());
            }
        }
        else{
            JOptionPane.showMessageDialog(null, "Pilih baris di tabel yang akan di hapus");
        }
    }
    
    public void isiField(int row){
        form.getTxtNMPembeli().setText(list.get(row).getNMPembeli());
        form.getCmbKDProduk().setSelectedItem(list.get(row).getKDProduk());
        form.getTxtAlamat().setText(list.get(row).getAlamat());
        form.getTxtHarga().setText(String.valueOf(list.get(row).getHarga()));
        form.getTxtTanggal().setText(list.get(row).getTanggal());
    }
}
