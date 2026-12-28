public class ResearchAssociate extends Employee {
    protected String fieldOfStudy;

    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email);
        this.fieldOfStudy = fieldOfStudy;
    }

    @Override
    public String getDetails() {
        return "ФИО: " + name + ", деятельность: " + fieldOfStudy;
    }
}