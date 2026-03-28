package co.edu.cesde.ga.repository;

import co.edu.cesde.ga.models.Student;
import co.edu.cesde.ga.models.Teacher;

import java.util.List;

public interface TeacherRepository {
  Teacher create(Teacher teacher);

  boolean delete(Long teacherId);

  boolean update(Teacher teacherUpdate);

  Teacher findById(Long teacherId);

  Teacher findByDocumentNumber(String documentNumber);

  List<Teacher> findAll();

  boolean existsByDocumentNumber(String documentNumber);

}
