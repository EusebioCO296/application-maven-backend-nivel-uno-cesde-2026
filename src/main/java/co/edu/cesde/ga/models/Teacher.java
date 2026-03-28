package co.edu.cesde.ga.models;

public class Teacher extends Person {
  private Long teacherId;

  public Teacher() {
    super();
    this.teacherId = null;
  }

  public Long getTeacherId() {
    return teacherId;
  }

  public void setTeacherId(Long teacherId) {
    this.teacherId = teacherId;
  }

  public Teacher(Long teacherId, String code, String documentNumber, String firstName, String lastName, Boolean status) {
    super(code, documentNumber, firstName, lastName, status);
    this.teacherId = teacherId;
  }

  @Override
  public String toString() {
    return "Teacher {" +
        ", code='" + getCode() + '\''+
        ", documentNumber='" + getDocumentNumber() + '\'' +
        ", firstName='" + getFirstName() + '\'' +
        ", lastName='" + getLastName() + '\'' +
        ", status='" + getStatus() +
        ", teacherId=" + teacherId +
        "}";
  }

}
