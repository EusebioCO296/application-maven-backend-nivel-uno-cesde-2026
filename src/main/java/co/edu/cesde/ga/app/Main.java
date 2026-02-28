package co.edu.cesde.ga.app;
import co.edu.cesde.ga.models.Person;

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
  }
}
