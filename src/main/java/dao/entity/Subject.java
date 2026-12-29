package dao.entity;

public class Subject {
    private int id;
    private String name;
    private int planned;
    private int professorId;

    public Subject() {
    }

    public Subject(int id, String name, int planned, int professorId) {
        this.id = id;
        this.name = name;
        this.planned = planned;
        this.professorId = professorId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPlanned() {
        return planned;
    }

    public void setPlanned(int planned) {
        this.planned = planned;
    }

    public int getProfessorId() {
        return professorId;
    }

    public void setProfessorId(int professorId) {
        this.professorId = professorId;
    }

    @Override
    public String toString() {
        return "Module{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", planned=" + planned +
                ", professor=" + professorId +
                '}';
    }
}
