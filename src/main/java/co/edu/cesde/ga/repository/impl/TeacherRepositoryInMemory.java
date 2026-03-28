package co.edu.cesde.ga.repository.impl;

import co.edu.cesde.ga.models.Teacher;
import co.edu.cesde.ga.repository.TeacherRepository;

import java.util.ArrayList;
import java.util.List;

public class TeacherRepositoryInMemory implements TeacherRepository {

  private List<Teacher> teachers;
  private Long nextTeacherId;

  public TeacherRepositoryInMemory() {
    this.teachers = new ArrayList<>();
    this.nextTeacherId = 1L;
  }

  @Override
  public Teacher create(Teacher teacher) {
    if (teacher == null) {
      return null;
    }
    if (findByDocumentNumber(teacher.getDocumentNumber())) {
      return null;
    }
    teacher.setTeacherId(nextTeacherId++);
    teachers.add(teacher);
    return teacher;
  }

  @Override
  public boolean delete(Long teacherId) {
    return false;
  }

  @Override
  public boolean update(Teacher teacherUpdate) {
    return false;
  }

  @Override
  public Teacher findById(Long teacherId) {
    return null;
  }

  @Override
  public boolean findByDocumentNumber(String documentNumber) {
    return false;
  }

  @Override
  public List<Teacher> findAll() {
    return List.of();
  }

  @Override
  public boolean existsByDocumentNumber(String documentNumber) {
    return false;
  }
}
