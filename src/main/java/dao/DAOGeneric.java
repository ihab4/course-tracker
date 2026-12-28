package dao;

import java.sql.SQLException;
import java.util.List;

public interface DAOGeneric<T> {
    T findById(int id) throws SQLException;
    List<T> findAll() throws ClassNotFoundException, SQLException;
}
