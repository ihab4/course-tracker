package dao;

import models.Subject;

import java.sql.SQLException;
import java.util.List;

public interface SubjectDAO {
    void save(Subject subject);
    Subject findById(int id);
    List<Subject> findAll() throws ClassNotFoundException, SQLException;
    boolean update(Subject subject);
    boolean delete(int id);

}
