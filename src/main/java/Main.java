import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;

import config.DatabaseConfig;


public class Main {
    public static List<Professor> getAllProfs() throws ClassNotFoundException, SQLException {
        List<Professor> profs = new ArrayList<>();

        Connection conn = DatabaseConfig.getConnection();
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


    public static void main(String[] args) throws SQLException, ClassNotFoundException {

        List<Professor> professors = getAllProfs();
        for (Professor p:professors){
            System.out.println(p);
        }



    }
}
