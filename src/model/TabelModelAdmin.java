package model;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import java.text.NumberFormat;
import java.util.Locale;

public class TabelModelAdmin extends AbstractTableModel{
    private List<Admin> la;
    private final NumberFormat nf = NumberFormat.getNumberInstance(new Locale("id", "ID"));
    
    public TabelModelAdmin(List<Admin> la) {
        this.la = la;
    }
    
    @Override
    public int getColumnCount(){
        return 3;
    }
    
    @Override
    public int getRowCount() {
        return la.size();
    }
    
    @Override
    public String getColumnName(int column){
        switch (column){
            case 0:
                return "No";
            case 1:
                return "Username";
            case 2: 
                return "Password";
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
                return la.get(row).getUn();
            case 2:
                return la.get(row).getPw();
            default:
                return null;
        }
    }
}
