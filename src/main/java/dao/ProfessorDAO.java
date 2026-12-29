package dao;

import java.util.List;

public interface ProfessorDAO <Professor, Integer> extends Dao <Professor, Integer> {
    void save(Professor professor);
    void update(Professor professor);
    void delete(Professor professor);
    Professor findById(Integer id);
    List<Professor> findAll();
}
