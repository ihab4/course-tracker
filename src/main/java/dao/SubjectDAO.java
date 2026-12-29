package dao;

import java.util.List;

public interface SubjectDAO <Subject,Integer> extends Dao <Subject,Integer> {
    void save(Subject subject);
    void update(Subject subject);
    void delete(Subject subject);
    Subject findById(Integer id);
    List<Subject> findAll();
}
