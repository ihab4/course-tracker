package dao.impl;

import config.DatabaseConfig;
import dao.SubjectDAO;
import models.Subject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SubjectDAOImpl implements SubjectDAO {

    public SubjectDAOImpl() throws SQLException, ClassNotFoundException {
    }

    Connection conn = DatabaseConfig.getConnection();

    @Override
    public void save(Subject subject) {
        System.out.println("saved");
    }

    @Override
    public Subject findById(int id) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM MODULE WHERE id_module=?");
        ps.setInt(1,1);
        ResultSet rs = ps.executeQuery();
        rs.next();
        System.out.println(rs.getString("name"));

        return new Subject();
    }

    @Override
    public List<Subject> findAll() throws ClassNotFoundException, SQLException {
        List<Subject> subjects = new ArrayList<>();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM MODULE");
        ResultSet rs = ps.executeQuery();

        while(rs.next()){
            Subject m = new Subject();
            m.setId(rs.getInt("id_module"));
            m.setName(rs.getString("name"));
            m.setPlanned(rs.getInt("planned_sessions"));
            m.setProfessorId(rs.getInt("id_professor"));
            subjects.add(m);
        }
        return subjects;
    }

    @Override
    public boolean update(Subject subject) {
        return false;
    }

    @Override
    public boolean delete(int id) {
        return false;
    }
}
