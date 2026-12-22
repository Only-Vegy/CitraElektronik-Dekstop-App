package daoInterface;

import java.util.List;
import model.Admin;

public interface InAdminDAO {
    public void insert (Admin a);
    public void update (Admin a);
    public void delete (int id_admin);
    public List<Admin> getAll();
}
