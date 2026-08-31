package com.example.SS5_BT1_3_4_5.dto;

public class CourseInstructorResponse {

    private Long id;
    private String name;
    private String email;

    public CourseInstructorResponse() {
    }

    public CourseInstructorResponse(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}