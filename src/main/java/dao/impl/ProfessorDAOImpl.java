package dao.impl;

import config.DatabaseConfig;
import dao.ProfessorDAO;
import models.Professor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProfessorDAOImpl implements ProfessorDAO {

    public ProfessorDAOImpl() throws SQLException, ClassNotFoundException {
    }

    Connection conn = DatabaseConfig.getConnection();

    @Override
    public void save(Professor professor) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("INSERT INTO PROFESSOR (first_name, last_name) " +
                "values (?,?)");
        ps.setString(1,professor.getFirstName());
        ps.setString(2,professor.getLastName());
        ps.executeUpdate();
    }

    @Override
    public Professor findById(int id) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM PROFESSOR WHERE id_professor=?");
        ps.setInt(1,id);
        ResultSet rs = ps.executeQuery();
        rs.next();
        Professor p = new Professor(rs.getInt("id_professor"),
                rs.getString("first_name"),
                rs.getString("last_name"));
        return p;
    }

    @Override
    public List<Professor> findAll() throws ClassNotFoundException, SQLException {
        List<Professor> profs = new ArrayList<>();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM PROFESSOR");
        ResultSet rs = ps.executeQuery();
        while(rs.next()){
            Professor p = new Professor();
            p.setId(rs.getInt("id_professor"));
            p.setFirstName(rs.getString("first_name"));
            p.setLastName(rs.getString("last_name"));
            profs.add(p);
        }
        return profs;
    }

    @Override
    public boolean update(Professor professor) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("UPDATE PROFESSOR SET first_name=?, last_name=?" +
                "WHERE id_professor=?");
        ps.setString(1,professor.getFirstName());
        ps.setString(2,professor.getLastName());
        ps.setInt(3,professor.getId());
        ps.executeUpdate();
        return false;

    }

    @Override
    public boolean delete(int id) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("DELETE FROM PROFESSOR WHERE id_professor=?");
        ps.setInt(1,id);
        ps.executeUpdate();
        return true;
    }
}
