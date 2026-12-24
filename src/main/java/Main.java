import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;

import io.github.cdimascio.dotenv.Dotenv;


public class Main {
    public static List<Professor> getAllProfs() throws ClassNotFoundException, SQLException {
        List<Professor> profs = new ArrayList<>();
        Class.forName("com.mysql.jdbc.Driver");

        Dotenv dotenv = Dotenv.load();

        String dbUrl = dotenv.get("DB_URL");
        String username = dotenv.get("DB_USERNAME");
        String password = dotenv.get("DB_PASSWORD");

        Connection conn = DriverManager.getConnection(dbUrl, username, password);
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
