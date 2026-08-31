package com.example.SS5_BT1_3_4_5.dto;

import com.example.SS5_BT1_3_4_5.enums.CourseStatus;

public class CourseResponse {

    private Long id;
    private String title;
    private CourseStatus status;
    private CourseInstructorResponse instructor;

    public CourseResponse() {
    }

    public CourseResponse(
            Long id,
            String title,
            CourseStatus status,
            CourseInstructorResponse instructor
    ) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.instructor = instructor;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public CourseStatus getStatus() {
        return status;
    }

    public CourseInstructorResponse getInstructor() {
        return instructor;
    }
}