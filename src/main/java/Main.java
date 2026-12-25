import java.sql.SQLException;
import java.util.List;

import dao.ProfessorDAO;
import dao.SessionDAO;
import dao.SubjectDAO;
import dao.impl.ProfessorDAOImpl;
import dao.impl.SessionDAOImpl;
import dao.impl.SubjectDAOImpl;
import models.Professor;
import models.Session;
import models.Subject;


public class Main {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        ProfessorDAO profImpl = new ProfessorDAOImpl();
        SubjectDAO subImpl = new SubjectDAOImpl();
        SessionDAO sessionImp = new SessionDAOImpl();


        List<Professor> allprofs = profImpl.findAll();
        List<Subject> subjects = subImpl.findAll();
        List<Session> sessions = sessionImp.findAll();

        subImpl.findById(1);

        System.out.println(allprofs);
        System.out.println(subjects);
        System.out.println(sessions);



    }
}
