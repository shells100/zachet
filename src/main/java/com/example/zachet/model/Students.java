package com.example.zachet.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("students")
public class Students {
    @Id
    private final int id;
    private final String name;
    private final int courseId;
    private final int groupId;

    public Students(int id, String name, int courseId, int groupId) {
        this.id = id;
        this.name = name;
        this.courseId = courseId;
        this.groupId = groupId;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCourseId() {
        return courseId;
    }

    public int getGroupId() {
        return groupId;
    }
}
