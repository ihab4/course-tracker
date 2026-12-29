package dao.entity;

import java.util.Date;

public class Session {
    private int id;
    private Date sessionDate;
    private int sessionNumber;
    private boolean watched;

    public Session() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getSessionDate() {
        return sessionDate;
    }

    public void setSessionDate(Date sessionDate) {
        this.sessionDate = sessionDate;
    }

    public int getSessionNumber() {
        return sessionNumber;
    }

    public void setSessionNumber(int sessionNumber) {
        this.sessionNumber = sessionNumber;
    }

    public boolean isWatched() {
        return watched;
    }

    public void setWatched(boolean watched) {
        this.watched = watched;
    }

    @Override
    public String toString() {
        return "Session{" +
                "id=" + id +
                ", sessionDate=" + sessionDate +
                ", sessionNumber=" + sessionNumber +
                ", watched=" + watched +
                '}';
    }
}
