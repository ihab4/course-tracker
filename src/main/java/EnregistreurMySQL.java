import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class EnregistreurMySQL {

    public static Connection mysqlConnection = null;
    
    Scanner scanner = new Scanner(System.in);

    private static final String dbUrl = "jdbc:mysql://localhost:3307/course_tracker";
    String userName = "";
    String passWord = "";

    public EnregistreurMySQL() {
    	if (mysqlConnection == null) {
	    	try {
	            Class.forName("com.mysql.cj.jdbc.Driver");

	            System.out.print("(MySQL) Nom d'utilisateur : ");
	            userName = scanner.nextLine();
	            System.out.print("(MySQL) Mot de passe : ");
	            passWord = scanner.nextLine();

	            mysqlConnection = DriverManager.getConnection(dbUrl, userName, passWord);
	            System.out.println("Connexion OK");
	    	}
	    	catch (Exception e) {
	    		e.printStackTrace();
	    	}
    	}
    }


    /*

    @Override
    public void enregistrer(Etudiant etu) {
//		if (mysqlConnection == null) {
//            System.err.println("La connexion à MySQL nest ouverte.");
//            return;
//        }

        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String dateNaissForm = format.format(etu.getDateNaissance());
        System.out.println("dateNaissForm : " + dateNaissForm);

        String sql = "INSERT INTO etudiants (CIN,nom,prenom,date_naissance) VALUES (?,?,?,?)";
        try {
//			PreparedStatement ps = mysqlConnection.prepareStatement(sql);
            PreparedStatement ps = MySQLConnection.getinstance().getConnection().prepareStatement(sql);
            ps.setString(1, etu.getCne());
            ps.setString(2, etu.getNom());
            ps.setString(3, etu.getPrenom());
            ps.setString(4, dateNaissForm);
            ps.executeUpdate();
            System.out.println("Enregistrement dans MySQL de : " + etu);
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
     */

}
