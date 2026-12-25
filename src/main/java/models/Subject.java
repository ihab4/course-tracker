package models;

public class Subject {
    private int id;
    private String name;
    private int planned;
    private Professor professor;

    public Subject() {
    }

    public Subject(int id, String name, int planned, Professor professor) {
        this.id = id;
        this.name = name;
        this.planned = planned;
        this.professor = professor;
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

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    @Override
    public String toString() {
        return "Module{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", planned=" + planned +
                ", professor=" + professor +
                '}';
    }
}
