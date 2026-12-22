package model;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import java.text.NumberFormat;
import java.util.Locale;

public class TabelModelPembelian extends AbstractTableModel{ 
    private List<Pembelian> lb;
    private final NumberFormat nf = NumberFormat.getNumberInstance(new Locale("id", "ID"));
    
    public TabelModelPembelian(List<Pembelian> lb) {
        this.lb = lb;
    }
    
    @Override
    public int getColumnCount(){
        return 6;
    }
    
    @Override
    public int getRowCount() {
        return lb.size();
    }
    
    @Override
    public String getColumnName(int column){
        switch (column){
            case 0:
                return "No";
            case 1:
                return "Nama Pembeli";
            case 2: 
                return "Kode Produk";
            case 3: 
                return "Alamat";
            case 4: 
                return "Harga";
            case 5: 
                return "Tanggal";
            default: 
                return null;
        }
    }
    
    @Override
    public Object getValueAt(int row, int column){
        switch (column){
            case 0:
                return row + 1;
            case 1:
                return lb.get(row).getNMPembeli();
            case 2:
                return lb.get(row).getKDProduk();
            case 3:
                return lb.get(row).getAlamat();
            case 4:
                int hargaRaw = lb.get(row).getHarga();
                return nf.format(hargaRaw);
            case 5:
                return lb.get(row).getTanggal();
            default:
                return null;
        }
    }
}
