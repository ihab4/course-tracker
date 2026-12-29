package dao;

import java.util.List;

public interface SessionDAO <Session, Integer> extends Dao <Session, Integer> {
    void save(Session session);
    void update(Session session);
    void delete(Session session);
    Session findById(Integer id);
    List<Session> findAll();
}
