package com.example.SS5_BT1_3_4_5.controller;

import com.example.SS5_BT1_3_4_5.dto.CourseResponse;
import com.example.SS5_BT1_3_4_5.dto.CourseResponseV2;
import com.example.SS5_BT1_3_4_5.enums.CourseStatus;
import com.example.SS5_BT1_3_4_5.response.ApiResponse;
import com.example.SS5_BT1_3_4_5.response.PageResponse;
import com.example.SS5_BT1_3_4_5.service.CourseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<CourseResponse>>> getCourses(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(required = false)
            String sortBy,

            @RequestParam(defaultValue = "DESC")
            Sort.Direction direction
    ) {

        Page<CourseResponse> result =
                courseService.getPagedCourses(
                        page,
                        size,
                        sortBy,
                        direction
                );

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Get courses successfully",
                        result
                )
        );
    }

    @GetMapping("/by-status")
    public ResponseEntity<ApiResponse<PageResponse<CourseResponse>>>
    getCoursesByStatus(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(required = false)
            String sortBy,

            @RequestParam(defaultValue = "DESC")
            Sort.Direction direction,

            @RequestParam(defaultValue = "ACTIVE")
            CourseStatus status
    ) {

        PageResponse<CourseResponse> result =
                courseService.getPagedCoursesByStatus(
                        page,
                        size,
                        sortBy,
                        direction,
                        status
                );

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Get courses by status successfully",
                        result
                )
        );
    }

    @GetMapping("/projection")
    public ResponseEntity<ApiResponse<Page<CourseResponseV2>>>
    getProjectedCourses(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(required = false)
            String sortBy,

            @RequestParam(defaultValue = "DESC")
            Sort.Direction direction
    ) {

        Page<CourseResponseV2> result =
                courseService.getProjectedCourses(
                        page,
                        size,
                        sortBy,
                        direction
                );

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Get courses with DTO projection successfully",
                        result
                )
        );
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<CourseResponse>>>
    searchCourses(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(required = false)
            String sortBy,

            @RequestParam(required = false)
            Sort.Direction direction,

            @RequestParam(required = false)
            String keyword,

            @RequestParam(required = false)
            CourseStatus status
    ) {

        Page<CourseResponse> result =
                courseService.searchCourses(
                        page,
                        size,
                        sortBy,
                        direction,
                        keyword,
                        status
                );

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Search courses successfully",
                        result
                )
        );
    }
}