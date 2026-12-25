package dao.impl;

import config.DatabaseConfig;
import dao.SessionDAO;
import models.Session;
import models.Subject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SessionDAOImpl implements SessionDAO {

    public SessionDAOImpl() throws SQLException, ClassNotFoundException {
    }

    Connection conn = DatabaseConfig.getConnection();
    @Override
    public void save(Session session) {

    }

    @Override
    public Session findById(int id) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM SESSION WHERE id_session=?");
        ps.setInt(1,1);
        ResultSet rs = ps.executeQuery();
        rs.next();
        System.out.println(rs.getString("name"));

        return new Session();
    }

    @Override
    public List<Session> findAll() throws SQLException, ClassNotFoundException {
        List<Session> sessions = new ArrayList<>();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM SESSION");
        ResultSet rs = ps.executeQuery();
        while (rs.next()){
            Session s=new Session();
            s.setId(rs.getInt("id_session"));
            s.setSessionDate(rs.getDate("session_date"));
            s.setSessionNumber(rs.getInt("session_number"));
            s.setWatched(rs.getBoolean("watched"));
            sessions.add(s);

        }
        return sessions;
    }

    @Override
    public boolean update(Session session) {
        return false;
    }

    @Override
    public boolean delete(int id) {
        return false;
    }
}
