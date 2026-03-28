package co.edu.cesde.ga.service;

import co.edu.cesde.ga.models.Student;

import java.util.List;

public interface StudentService {

  Student create(Student student);

  boolean update(Student studentUpdate);

  boolean delete(Long StudentId);

  Student findByDocumentNumber(String documentNumber);

  List<Student> findAll();

}
