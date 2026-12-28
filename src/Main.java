import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Faculty f = new Faculty("ФКН");
        Institute i = new Institute("Кафедра программирования", "ул. Университетская, 1");

        Lecturer l = new Lecturer(101, "Иванов И.И.", "ivanov@univ.ru", "Программирование");
        Course c = new Course(1, "Java", 4.0f);
        Project p = new Project("UML Lab", new Date(), new Date());

        System.out.println(f.getName());
        System.out.println(i.getName() + " — " + i.getAddress());
        System.out.println(l.getDetails());
        l.teachCourse(c);
        System.out.println(c.getDetails());
        System.out.println(p.getDetails());
        System.out.println("Всего сотрудников: " + Employee.counter);
    }
}