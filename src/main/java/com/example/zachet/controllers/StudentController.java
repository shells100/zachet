package com.example.zachet.controllers;

import com.example.zachet.model.Students;
import com.example.zachet.model.StudentRequest;
import com.example.zachet.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/student")
    public ResponseEntity<Iterable<Students>> getStudent() {
        return ResponseEntity.ok(service.selectStudents());
    }

    @PostMapping("/student")
    public ResponseEntity<Void> postStudent(@RequestBody StudentRequest req) {
        service.addStudent(req);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/student/update/{id}")
    public ResponseEntity<Void> updateStudent(@PathVariable int id,
                                            @RequestBody StudentRequest req) {
        service.updateStudent(id, req);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/student/delete/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable int id) {
        service.deleteStudent(id);
        return ResponseEntity.ok().build();
    }
}
