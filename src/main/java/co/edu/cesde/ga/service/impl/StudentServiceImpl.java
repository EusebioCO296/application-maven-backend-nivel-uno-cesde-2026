package co.edu.cesde.ga.service.impl;

import co.edu.cesde.ga.models.Student;
import co.edu.cesde.ga.repository.StudentRepository;
import co.edu.cesde.ga.service.StudentService;

public class StudentServiceImpl implements StudentService {

  private final StudentRepository studentRepository;

  public StudentServiceImpl(StudentRepository studentRepository) {
    this.studentRepository = studentRepository;
  }

  @Override
  public Student create(Student student) {
    if (isInvalidStudent(student) || studentRepository.existsByDocumentNumber(student.getDocumentNumber())) {
      return null;
    }
    return studentRepository.create(student);
  }

  @Override
  public boolean delete(Long studentId) {
    if (studentId == null) {
      return false;
    }
    return false;
  }

  private boolean isInvalidStudent(Student student) {
    return student.getStudentId() == null
        || !isNotBlank(student.getCode())
        || !isNotBlank(student.getDocumentNumber())
        || !isNotBlank(student.getFirstName())
        || !isNotBlank(student.getLastName())
        || student.getStatus() == null
        || !isNotBlank(student.getBirthDate());
  }

  private boolean isNotBlank(String value) {
    return value != null && !value.isBlank();
  }
}
