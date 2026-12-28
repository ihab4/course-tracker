package dao.impl;

import config.DatabaseConfig;
import dao.DAOGeneric;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import models.Professor;

public class DAOGenericImpl<T> implements DAOGeneric <T>{
    public DAOGenericImpl() throws SQLException, ClassNotFoundException {
    }

    Connection conn = DatabaseConfig.getConnection();

    @Override
    public T findById(int id) throws SQLException {
        return null;
    }

    @Override
    public List<T> findAll() throws ClassNotFoundException, SQLException {
        return List.of();
    }
}
