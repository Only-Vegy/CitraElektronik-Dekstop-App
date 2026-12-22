package model;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import java.text.NumberFormat;
import java.util.Locale;

public class TabelModelSupplier extends AbstractTableModel{
    private List<Supplier> ls;
    private final NumberFormat nf = NumberFormat.getNumberInstance(new Locale("id", "ID"));
    
    public TabelModelSupplier(List<Supplier> ls) {
        this.ls = ls;
    }
    
    @Override
    public int getColumnCount(){
        return 4;
    }
    
    @Override
    public int getRowCount() {
        return ls.size();
    }
    
    @Override
    public String getColumnName(int column){
        switch (column){
            case 0:
                return "No";
            case 1:
                return "Nama Supplier";
            case 2: 
                return "NO Telepon";
            case 3: 
                return "Alamat";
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
                return ls.get(row).getNMSuppl();
            case 2:
                return ls.get(row).getNOTelp();
            case 3:
                return ls.get(row).getAlamat();
            default:
                return null;
        }
    }
}
