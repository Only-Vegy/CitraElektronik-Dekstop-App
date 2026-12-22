package daoInterface;

import java.util.List;
import model.Produk;

public interface InProdukDAO {
    public void insert (Produk p);
    public void update (Produk p);
    public void delete (int id_produk);
    public List<Produk> getAll();
}