package co.edu.cesde.ga.app;
import co.edu.cesde.ga.models.Person;
import co.edu.cesde.ga.models.Student;
import co.edu.cesde.ga.models.Teacher;

public class Main {
  public static void main(String[] args) {
    System.out.println("Hello World!");
    Person person = new Person();
    Person person2 = new Person();
    Person person3 = new Person();

    person.setFirstName("John");
    person.getFirstName();
    person2.setFirstName("Poirot");
    person2.getFirstName();
    person3.setFirstName("Jane");
    person3.getFirstName();

    Person person4 = new Person(1L,"123","1000000001","Juan","Pertuz",true);
    person4.getFirstName();

    Teacher teacher = new Teacher();
    teacher.setFirstName("Ana");
    System.out.println(teacher.toString());

    Student student2 = new Student(2L, "1235", "987654321", "Laura", "Campo", true, "2002-02-18");
    System.out.println(student2.toString());

    Teacher teacher2 = new Teacher(3L, "1236", "555555555", "Pedro", "Pérez", true);
    System.out.println(teacher2.toString());

  }
}
