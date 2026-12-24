package dao;

import models.Professor;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;


public interface ProfessorDAO {
    void save(Professor professor);
    Optional<Professor> findById(int id);
    List<Professor> findAll() throws ClassNotFoundException, SQLException;
    boolean update(Professor professor);
    boolean delete(int id);

}
