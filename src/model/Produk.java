package model;

public class Produk {
    private int id_produk;
    private String kd_produk;
    private String nm_produk;
    private String merek;
    private String kategori;
    private int harga;
    private int stok;

    public int getIdProduk() {
        return id_produk;
    }

    public void setIdProduk(int id_produk) {
        this.id_produk = id_produk;
    }

    public String getKDProduk() {
        return kd_produk;
    }

    public void setKDProduk(String kd_produk) {
        this.kd_produk = kd_produk;
    }

    public String getNMProduk() {
        return nm_produk;
    }

    public void setNMProduk(String nm_produk) {
        this.nm_produk = nm_produk;
    }

    public String getMerek() {
        return merek;
    }

    public void setMerek(String merek) {
        this.merek = merek;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public int getHarga() {
        return harga;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }
}