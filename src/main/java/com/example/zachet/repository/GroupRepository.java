package com.example.zachet.repository;

import com.example.zachet.model.Groups;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;

public interface GroupRepository extends CrudRepository<Groups, Integer> {
    @Query("UPDATE groups SET title = :title WHERE id = :id")
    @Modifying
    void update(String title, int id);
}
