package com.example.zachet.controllers;

import com.example.zachet.model.Courses;
import com.example.zachet.model.CourseRequest;
import com.example.zachet.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class CourseController {
    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @GetMapping("/course")
    public ResponseEntity<Iterable<Courses>> getCourse() {
        return ResponseEntity.ok(service.selectCourses());
    }

    @PostMapping("/course")
    public ResponseEntity<Void> postCourse(@RequestBody CourseRequest req) {
        service.addCourse(req);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/course/update/{id}")
    public ResponseEntity<Void> updateCourse(@PathVariable int id,
                                             @RequestBody CourseRequest req) {
        service.updateCourse(id, req);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/course/delete/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable int id) {
        service.deleteCourse(id);
        return ResponseEntity.ok().build();
    }
}
