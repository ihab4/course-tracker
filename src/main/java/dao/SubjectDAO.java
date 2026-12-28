package dao;

import models.Subject;

import java.sql.SQLException;
import java.util.List;

public interface SubjectDAO {
    void save(Subject subject);
    Subject findById(int id) throws SQLException;
    List<Subject> findAll() throws ClassNotFoundException, SQLException;
    void update(Subject subject);
    void delete(int id);

}
