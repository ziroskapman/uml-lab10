public class Lecturer extends ResearchAssociate {
    public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email, fieldOfStudy);
    }

    public void teachCourse(Course c) {
        System.out.println(name + " учит " + c.getName());
    }
}