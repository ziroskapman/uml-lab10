public abstract class Employee {
    protected int ssNo;
    protected String name;
    protected String email;
    public static int counter = 0;

    public Employee(int ssNo, String name, String email) {
        this.ssNo = ssNo;
        this.name = name;
        this.email = email;
        counter++;
    }

    public abstract String getDetails();
}