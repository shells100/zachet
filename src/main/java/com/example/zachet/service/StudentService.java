package com.example.zachet.service;

import com.example.zachet.model.Students;
import com.example.zachet.model.StudentRequest;
import com.example.zachet.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public void addStudent(StudentRequest req) {
        repository.save(new Students(0, req.name(), req.courseId(), req.groupId()));
    }

    public Iterable<Students> selectStudents() {
        return repository.findAll();
    }

    public void updateStudent(int id, StudentRequest req) {
        repository.update(req.name(), req.courseId(), req.groupId(), id);
    }

    public void deleteStudent(int id) {
        repository.deleteById(id);
    }
}
