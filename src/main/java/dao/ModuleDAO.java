package dao;

import models.Professor;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface ModuleDAO {
    void save(Module module);

    void save(models.Module module);

    Module findById(int id);
    List<Module> findAll() throws ClassNotFoundException, SQLException;
    boolean update(Module module);
    boolean delete(int id);

}
