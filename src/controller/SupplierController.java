package controller;

import dao.SupplierDAO;
import java.util.List;
import javax.swing.JOptionPane;
import model.Supplier;
import model.TabelModelSupplier;
import view.SupplierForm;

public class SupplierController {
    private SupplierForm form;
    private SupplierDAO dao;
    private List<Supplier> list;
    
    public SupplierController(SupplierForm form){
        this.form = form;
        dao = new SupplierDAO();
        list = dao.getAll();
    }
    
    public void reset(){
        form.getTxtNMSuppl().setText("");
        form.getTxtNOTelp().setText("");
        form.getTxtAlamat().setText("");
    }
    
    public void isiTable(){
        list = dao.getAll();
        TabelModelSupplier table = new TabelModelSupplier(list);
        form.getTblSuppl().setModel(table);
    }
    
    public void insert(){
        try{
            Supplier s = new Supplier();
            s.setNMSuppl(form.getTxtNMSuppl().getText());
            s.setNOTelp(form.getTxtNOTelp().getText());
            s.setAlamat(form.getTxtAlamat().getText());
            
            dao.insert(s);
            JOptionPane.showMessageDialog(null, "Insert data berhasil!");
            isiTable();
            reset();
        }
        catch (Exception e){
            JOptionPane.showMessageDialog(null, "Insert data gagal: " + e.getMessage());
        }
    }
    
    public void update(){
        int row = form.getTblSuppl().getSelectedRow();
    
        if (row != -1){
            try{
                Supplier s = new Supplier();
                s.setIdSuppl(list.get(row).getIdSuppl());
                s.setNMSuppl(form.getTxtNMSuppl().getText());
                s.setNOTelp(form.getTxtNOTelp().getText());
                s.setAlamat(form.getTxtAlamat().getText());
                
                dao.update(s);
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
        int row = form.getTblSuppl().getSelectedRow();
        
        if (row != -1){
            try{
                int id = list.get(row).getIdSuppl();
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
        form.getTxtNMSuppl().setText(list.get(row).getNMSuppl());
        form.getTxtNOTelp().setText(list.get(row).getNOTelp());
        form.getTxtAlamat().setText(list.get(row).getAlamat());
    }
}
