package model;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import java.text.NumberFormat;
import java.util.Locale;

public class TabelModelProduk extends AbstractTableModel{
    private List<Produk> lp;
    private final NumberFormat nf = NumberFormat.getNumberInstance(new Locale("id", "ID"));
    
    public TabelModelProduk(List<Produk> lp) {
        this.lp = lp;
    }
    
    @Override
    public int getColumnCount(){
        return 7;
    }
    
    @Override
    public int getRowCount() {
        return lp.size();
    }
    
    @Override
    public String getColumnName(int column){
        switch (column){
            case 0:
                return "No";
            case 1:
                return "Kode Produk";
            case 2: 
                return "Nama Produk";
            case 3: 
                return "Merek";
            case 4: 
                return "Kategori";
            case 5: 
                return "Harga";
            case 6: 
                return "Stok";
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
                return lp.get(row).getKDProduk();
            case 2:
                return lp.get(row).getNMProduk();
            case 3:
                return lp.get(row).getMerek();
            case 4:
                return lp.get(row).getKategori();
            case 5:
                int hargaRaw = lp.get(row).getHarga();
                return nf.format(hargaRaw);
            case 6:
                return lp.get(row).getStok();
            default:
                return null;
        }
    }
}
