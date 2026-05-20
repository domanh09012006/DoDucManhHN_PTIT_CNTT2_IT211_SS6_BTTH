package org.example.btth.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.btth.model.Student;
import org.example.btth.repository.StudentRepository;
import org.example.btth.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;

    @Override
    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    @Override
    public Student getById(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "khong tim thay sinh vien"));
    }

    @Override
    public Student update(Long id, Student student) {
        Student old = getById(id);

        old.setFullName(student.getFullName());
        old.setEmail(student.getEmail());
        old.setGpa(student.getGpa());

        return studentRepository.save(old);
    }

    @Override
    public void delete(Long id) {
        Student student = getById(id);
        studentRepository.delete(student);
    }

    @Override
    public Student create(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Student patch(Long id, Student student) {
        Student old = getById(id);

        if (student.getFullName() != null) {
            old.setFullName(student.getFullName());
        }

        if (student.getEmail() != null) {
            old.setEmail(student.getEmail());
        }
        if (student.getGpa() != null && student.getGpa() > 0) {
            old.setGpa(student.getGpa());
        }
        return studentRepository.save(old);
    }
}
