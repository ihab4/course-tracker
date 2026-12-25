import java.sql.SQLException;
import java.util.List;

import dao.ProfessorDAO;
import dao.impl.ProfessorDAOImpl;
import dao.impl.SubjectDAOImpl;
import models.Professor;
import models.Subject;


public class Main {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        ProfessorDAO profImpl = new ProfessorDAOImpl();
        SubjectDAOImpl subImpl = new SubjectDAOImpl();


        List<Professor> allprofs = profImpl.findAll();
        List<Subject> subjects = subImpl.findAll();

        subImpl.findById(1);

        System.out.println(allprofs);
        System.out.println(subjects);



    }
}
