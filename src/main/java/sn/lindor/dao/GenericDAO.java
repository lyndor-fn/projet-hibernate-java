package sn.lindor.dao;

import java.util.List;

public interface GenericDAO<T, ID> {

    T create(T entity);

    T update(ID id, T entity);

    List<T> liste();

    void delete(ID id);

    T find(ID id);
}
