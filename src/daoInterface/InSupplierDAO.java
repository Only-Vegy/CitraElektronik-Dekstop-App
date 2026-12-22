package daoInterface;

import java.util.List;
import model.Supplier;

public interface InSupplierDAO {
    public void insert (Supplier s);
    public void update (Supplier s);
    public void delete (int id_suppl);
    public List<Supplier> getAll();
}