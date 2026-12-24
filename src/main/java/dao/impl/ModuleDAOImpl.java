package dao.impl;

import config.DatabaseConfig;
import dao.ModuleDAO;
import models.Module;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ModuleDAOImpl implements ModuleDAO {

    public ModuleDAOImpl() throws SQLException, ClassNotFoundException {
    }

    Connection conn = DatabaseConfig.getConnection();

    @Override
    public void save(Module module) {
        System.out.println("saved");
    }

    @Override
    public Module findById(int id) {
        return new Module();
    }

    @Override
    public List<Module> findAll() throws ClassNotFoundException, SQLException {
        List<Module> modules = new ArrayList<>();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM MODULE");
        ResultSet rs = ps.executeQuery();

        while(rs.next()){
            Module m = new Module();
            m.setId(rs.getInt("id_module"));
            m.setName(rs.getString("name"));
            m.setPlanned(rs.getInt("planned"));
            modules.add(m);
        }
        return modules;
    }

    @Override
    public boolean update(Module module) {
        return false;
    }

    @Override
    public boolean delete(int id) {
        return false;
    }
}
