package com.example.zachet.model;

import org.springframework.data.annotation.Id;

public class Courses {
    @Id
    private final int id;
    private final String title;

    public Courses(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
}
