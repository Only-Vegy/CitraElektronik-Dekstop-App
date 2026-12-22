package model;

public class Pembelian {
    private int id_pembelian;
    private String nm_pembeli;
    private String kd_produk;
    private String alamat;
    private String tanggal;
    private int harga;

    public int getIdPembelian() {
        return id_pembelian;
    }

    public void setIdPembelian(int id_Pembelian) {
        this.id_pembelian = id_Pembelian;
    }

    public String getNMPembeli() {
        return nm_pembeli;
    }

    public void setNMPembeli(String nm_pembeli) {
        this.nm_pembeli = nm_pembeli;
    }

    public String getKDProduk() {
        return kd_produk;
    }

    public void setKDProduk(String kd_produk) {
        this.kd_produk = kd_produk;
    }

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public int getHarga() {
        return harga;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    
}