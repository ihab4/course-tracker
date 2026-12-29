package dao;

import java.util.List;

public interface Dao <E,I> {
    void save(E e);
    void update(E e);
    void delete(E e);
    E findById(I i);
    List<E> findAll();
}
