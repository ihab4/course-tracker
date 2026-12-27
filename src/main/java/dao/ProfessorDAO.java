package dao;

import models.Professor;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;


public interface ProfessorDAO {
    void save(Professor professor) throws SQLException;
    Professor findById(int id) throws SQLException;
    List<Professor> findAll() throws ClassNotFoundException, SQLException;
    boolean update(Professor professor) throws SQLException;
    boolean delete(int id) throws SQLException;

}
