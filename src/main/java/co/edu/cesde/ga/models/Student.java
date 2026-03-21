package co.edu.cesde.ga.models;

public class Student extends Person {

  private String birthDate;
  private Long studentId;

  public Student(){
    super();
    this.studentId = null;
    this.birthDate = null;
  }

  public Student(Long studentId, String code, String documentNumber, String firstname, String lastName, Boolean status, String birthDate){
    super(code, documentNumber, firstname, lastName, status);
    this.birthDate = birthDate;
    this.studentId = studentId;
  }

  public String getBirthDate() {
    return birthDate;
  }

  public void setBirthDate(String birthDate) {
    this.birthDate = birthDate;
  }

  public Long getStudentId() {
    return studentId;
  }

  public void setStudentId(Long studentId) {
    this.studentId = studentId;
  }

  @Override
  public String toString(){
    return "Student {" +
        ", code='" + getCode() + '\''+
        ", documentNumber='" + getDocumentNumber() + '\'' +
        ", firstName='" + getFirstName() + '\'' +
        ", lastName='" + getLastName() + '\'' +
        ", status='" + getStatus() +
        ", teacherId=" + studentId +
        "}";
  }
}
