package com.example.zachet.service;

import com.example.zachet.model.Courses;
import com.example.zachet.model.CourseRequest;
import com.example.zachet.repository.CourseRepository;
import org.springframework.stereotype.Service;

@Service
public class CourseService {
    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public void addCourse(CourseRequest req) {
        repository.save(new Courses(0, req.title()));
    }

    public Iterable<Courses> selectCourses() {
        return repository.findAll();
    }

    public void updateCourse(int id, CourseRequest req) {
        repository.update(req.title(), id);
    }

    public void deleteCourse(int id) {
        repository.deleteById(id);
    }
}
