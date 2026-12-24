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
import java.util.Optional;

public class ProfessorDAOImpl implements ProfessorDAO {

    public ProfessorDAOImpl() throws SQLException, ClassNotFoundException {
    }

    Connection conn = DatabaseConfig.getConnection();

    @Override
    public void save(Professor professor){
        System.out.println("saved");
    }

    @Override
    public Optional<Professor> findById(int id){
        return Optional.empty();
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
    public boolean update(Professor professor){
        return false;
    }

    @Override
    public boolean delete(int id){
        return false;
    }
}
