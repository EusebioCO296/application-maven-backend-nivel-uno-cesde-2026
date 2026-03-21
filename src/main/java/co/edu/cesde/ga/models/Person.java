package co.edu.cesde.ga.models;

public abstract class Person {


  protected String code;
  protected String documentNumber;
  protected String firstName;
  protected String lastName;
  protected Boolean status;

  public Person(String code, String documentNumber, String firstname, String lastName, Boolean status) {
  }

  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }

  public String getDocumentNumber() {
    return documentNumber;
  }

  public void setDocumentNumber(String documentNumber) {
    this.documentNumber = documentNumber;
  }

  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public boolean getStatus() {
    return status;
  }

  public void setStatus(boolean status) {
    this.status = status;
  }

  protected Person(String code, String documentNumber, String firstName, String lastName, boolean status) {
    this.code = code;
    this.documentNumber = documentNumber;
    this.firstName = firstName;
    this.lastName = lastName;
    this.status = status;
  }

  protected Person() {}


  @Override
  public String toString() {
    return "Person { " +
        "code= " + code +
        ", document number= " + documentNumber +
        ", firstName" + firstName +
        ", lastName" + lastName +
        ", status" + status +
        " }";
  }

}


