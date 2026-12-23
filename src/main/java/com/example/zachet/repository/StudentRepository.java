package com.example.zachet.repository;

import com.example.zachet.model.Students;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;

public interface StudentRepository extends CrudRepository<Students, Integer> {
    @Query("UPDATE students SET name = :name, course_id = :courseId, group_id = :groupId WHERE id = :id")
    @Modifying
    void update(String name, int courseId, int groupId, int id);
}
