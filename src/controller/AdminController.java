package controller;

import dao.AdminDAO;
import java.util.List;
import javax.swing.JOptionPane;
import model.Admin;
import model.TabelModelAdmin;
import view.AdminForm;

public class AdminController {
    private AdminForm form;
    private AdminDAO dao;
    private List<Admin> list;
    
    public AdminController(AdminForm form){
        this.form = form;
        dao = new AdminDAO();
        list = dao.getAll();
    }
    
    public void reset(){
        form.getTxtun().setText("");
        form.getTxtpw().setText("");
    }
    
    public void isiTable(){
        list = dao.getAll();
        TabelModelAdmin table = new TabelModelAdmin(list);
        form.getTblAdmin().setModel(table);
    }
    
    public void insert(){
        try{
            Admin a = new Admin();
            a.setUn(form.getTxtun().getText());
            a.setPw(form.getTxtpw().getText());
            
            dao.insert(a);
            JOptionPane.showMessageDialog(null, "Insert data berhasil!");
            isiTable();
            reset();
        }
        catch (Exception e){
            JOptionPane.showMessageDialog(null, "Insert data gagal: " + e.getMessage());
        }
    }
    
    public void update(){
        int row = form.getTblAdmin().getSelectedRow();
    
        if (row != -1){
            try{
                Admin a = new Admin();
                a.setIdAdmin(list.get(row).getIdAdmin());
                a.setUn(form.getTxtun().getText());
                a.setPw(form.getTxtpw().getText());
                
                dao.update(a);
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
        int row = form.getTblAdmin().getSelectedRow();
        
        if (row != -1){
            try{
                int id = list.get(row).getIdAdmin();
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
        form.getTxtun().setText(list.get(row).getUn());
        form.getTxtpw().setText(list.get(row).getPw());
    }
}
