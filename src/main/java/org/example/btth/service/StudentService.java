package org.example.btth.service;

import org.example.btth.model.Student;

import java.util.List;

public interface StudentService {
    List<Student> getAll();
    Student getById(Long id);
    Student update(Long id, Student student);
    void delete(Long id);
    Student create(Student student);
    Student patch(Long id, Student student);

}
