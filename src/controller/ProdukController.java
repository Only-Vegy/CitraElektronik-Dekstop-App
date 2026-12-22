package controller;

import dao.ProdukDAO;
import java.util.List;
import javax.swing.JOptionPane;
import model.Produk;
import model.TabelModelProduk;
import view.ProdukForm;

public class ProdukController {
    private ProdukForm form;
    private ProdukDAO dao;
    private List<Produk> list;
    
    public ProdukController(ProdukForm form){
        this.form = form;
        dao = new ProdukDAO();
        list = dao.getAll();
    }
    
    public void reset(){
        form.getTxtKDProduk().setText("");
        form.getTxtNMProduk().setText("");
        form.getTxtMerek().setText("");
        form.getTxtHarga().setText("");
        form.getTxtStok().setText("");
        form.getCmbKategori().setSelectedIndex(0);
    }
    
    public void isiTable(){
        list = dao.getAll();
        TabelModelProduk table = new TabelModelProduk(list);
        form.getTblProduk().setModel(table);
    }
    
    public void insert(){
        try{
            Produk p = new Produk();
            p.setKDProduk(form.getTxtKDProduk().getText());
            p.setNMProduk(form.getTxtNMProduk().getText());
            p.setMerek(form.getTxtMerek().getText());
            p.setHarga(Integer.parseInt(form.getTxtHarga().getText()));
            p.setStok(Integer.parseInt(form.getTxtStok().getText()));
            p.setKategori(form.getCmbKategori().getSelectedItem().toString());
            
            dao.insert(p);
            JOptionPane.showMessageDialog(null, "Insert data berhasil!");
            isiTable();
            reset();
        }
        catch (Exception e){
            JOptionPane.showMessageDialog(null, "Insert data gagal: " + e.getMessage());
        }
    }
    
    public void update(){
        int row = form.getTblProduk().getSelectedRow();
    
        if (row != -1){
            try{
                Produk p = new Produk();
                p.setIdProduk(list.get(row).getIdProduk());
                p.setKDProduk(form.getTxtKDProduk().getText());
                p.setNMProduk(form.getTxtNMProduk().getText());
                p.setMerek(form.getTxtMerek().getText());
                p.setKategori(form.getCmbKategori().getSelectedItem().toString());
                p.setHarga(Integer.parseInt(form.getTxtHarga().getText()));
                p.setStok(Integer.parseInt(form.getTxtStok().getText()));
                
                dao.update(p);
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
        int row = form.getTblProduk().getSelectedRow();
        
        if (row != -1){
            try{
                int id = list.get(row).getIdProduk();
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
        form.getTxtKDProduk().setText(list.get(row).getKDProduk());
        form.getTxtNMProduk().setText(list.get(row).getNMProduk());
        form.getTxtMerek().setText(list.get(row).getMerek());
        form.getCmbKategori().setSelectedItem(list.get(row).getKategori());
        form.getTxtHarga().setText(String.valueOf(list.get(row).getHarga()));
        form.getTxtStok().setText(String.valueOf(list.get(row).getStok()));
    }
}
