import java.util.Date;

public class Project {
    private String name;
    private Date start;
    private Date end;

    public Project(String name, Date start, Date end) {
        this.name = name;
        this.start = start;
        this.end = end;
    }

    public String getDetails() {
        return "Проект: " + name + " [" + start + " - " + end + "]";
    }
}