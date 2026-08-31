package com.example.SS5_BT1_3_4_5.service;

import com.example.SS5_BT1_3_4_5.dto.CourseInstructorResponse;
import com.example.SS5_BT1_3_4_5.dto.CourseResponse;
import com.example.SS5_BT1_3_4_5.dto.CourseResponseV2;
import com.example.SS5_BT1_3_4_5.entity.Course;
import com.example.SS5_BT1_3_4_5.enums.CourseStatus;
import com.example.SS5_BT1_3_4_5.repository.CourseRepository;
import com.example.SS5_BT1_3_4_5.response.PageResponse;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class CourseServiceImpl implements CourseService {

    private static final Set<String> ALLOWED_SORT_FIELDS =
            Set.of("id", "title", "status");

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public Page<CourseResponse> getPagedCourses(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction
    ) {

        page = normalizePage(page);
        size = normalizeSize(size);

        Sort sort;

        if (sortBy == null || sortBy.isBlank()) {
            sort = Sort.by(
                    direction == null
                            ? Sort.Direction.DESC
                            : direction,
                    "id"
            );
        } else {
            sortBy = normalizeSortField(sortBy);

            sort = Sort.by(
                    direction == null
                            ? Sort.Direction.DESC
                            : direction,
                    sortBy
            );
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Course> courses =
                courseRepository.findAll(pageable);

        return courses.map(this::mapToCourseResponse);
    }

    @Override
    public PageResponse<CourseResponse> getPagedCoursesByStatus(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction,
            CourseStatus status
    ) {

        page = normalizePage(page);
        size = normalizeSize(size);

        Sort sort = buildSort(sortBy, direction);

        Pageable pageable =
                PageRequest.of(page, size, sort);

        Page<Course> courses =
                courseRepository.findAllByStatus(
                        status,
                        pageable
                );

        Page<CourseResponse> response =
                courses.map(this::mapToCourseResponse);

        return new PageResponse<>(response);
    }

    @Override
    public Page<CourseResponseV2> getProjectedCourses(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction
    ) {

        page = normalizePage(page);
        size = normalizeSize(size);

        Sort sort = buildSort(sortBy, direction);

        Pageable pageable =
                PageRequest.of(page, size, sort);

        return courseRepository.findAllProjected(pageable);
    }

    @Override
    public Page<CourseResponse> searchCourses(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction,
            String keyword,
            CourseStatus status
    ) {

        page = normalizePage(page);
        size = normalizeSize(size);

        Sort sort = buildSort(sortBy, direction);

        Pageable pageable =
                PageRequest.of(page, size, sort);

        keyword = normalizeKeyword(keyword);

        Page<Course> courses =
                courseRepository.searchCourses(
                        status,
                        keyword,
                        pageable
                );

        return courses.map(this::mapToCourseResponse);
    }

    private int normalizePage(int page) {
        return Math.max(page, 0);
    }

    private int normalizeSize(int size) {
        return size <= 0 ? 10 : size;
    }

    private Sort buildSort(
            String sortBy,
            Sort.Direction direction
    ) {

        if (direction == null) {
            return Sort.unsorted();
        }

        if (sortBy == null || sortBy.isBlank()) {
            return Sort.unsorted();
        }

        sortBy = normalizeSortField(sortBy);

        return Sort.by(direction, sortBy);
    }

    private String normalizeSortField(String sortBy) {

        if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
            return "id";
        }

        return sortBy;
    }

    private String normalizeKeyword(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return null;
        }

        return keyword.trim();
    }

    private CourseResponse mapToCourseResponse(Course course) {

        CourseInstructorResponse instructorResponse = null;

        if (course.getInstructor() != null) {

            instructorResponse = new CourseInstructorResponse(
                    course.getInstructor().getId(),
                    course.getInstructor().getName(),
                    course.getInstructor().getEmail()
            );
        }

        return new CourseResponse(
                course.getId(),
                course.getTitle(),
                course.getStatus(),
                instructorResponse
        );
    }
}