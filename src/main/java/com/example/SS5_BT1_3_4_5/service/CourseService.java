package com.example.SS5_BT1_3_4_5.service;

import com.example.SS5_BT1_3_4_5.dto.CourseResponse;
import com.example.SS5_BT1_3_4_5.dto.CourseResponseV2;
import com.example.SS5_BT1_3_4_5.enums.CourseStatus;
import com.example.SS5_BT1_3_4_5.response.PageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

public interface CourseService {

    Page<CourseResponse> getPagedCourses(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction
    );

    PageResponse<CourseResponse> getPagedCoursesByStatus(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction,
            CourseStatus status
    );

    Page<CourseResponseV2> getProjectedCourses(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction
    );

    Page<CourseResponse> searchCourses(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction,
            String keyword,
            CourseStatus status
    );
}