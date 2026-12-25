package dao;

import models.Session;

import java.sql.SQLException;
import java.util.List;

public interface SessionDAO {
    void save(Session session);
    Session findById(int id) throws SQLException;
    List<Session> findAll() throws SQLException, ClassNotFoundException;
    boolean update(Session session);
    boolean delete(int id);

}
