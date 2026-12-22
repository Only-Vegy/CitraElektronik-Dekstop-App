package daoInterface;

import java.util.List;
import model.Pembelian;

public interface InPembelianDAO {
    public void insert (Pembelian b);
    public void update (Pembelian b);
    public void delete (int id_pembelian);
    public List<Pembelian> getAll();
}
