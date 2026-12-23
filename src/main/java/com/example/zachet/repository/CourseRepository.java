package com.example.zachet.repository;

import com.example.zachet.model.Courses;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;

public interface CourseRepository extends CrudRepository<Courses, Integer> {
    @Query("UPDATE courses SET title = :title WHERE id = :id")
    @Modifying
    void update(String title, int id);
}
