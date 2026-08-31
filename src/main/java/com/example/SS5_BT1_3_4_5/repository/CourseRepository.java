package com.example.SS5_BT1_3_4_5.repository;

import com.example.SS5_BT1_3_4_5.dto.CourseResponseV2;
import com.example.SS5_BT1_3_4_5.entity.Course;
import com.example.SS5_BT1_3_4_5.enums.CourseStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CourseRepository extends JpaRepository<Course, Long> {

    @Query("""
            SELECT c
            FROM Course c
            WHERE c.status = :status
            """)
    Page<Course> findAllByStatus(
            @Param("status") CourseStatus status,
            Pageable pageable
    );


    @Query("""
            SELECT new com.example.SS5_BT1_3_4_5.dto.CourseResponseV2(
                c.id,
                c.title,
                c.status
            )
            FROM Course c
            """)
    Page<CourseResponseV2> findAllProjected(Pageable pageable);


    @Query("""
            SELECT c
            FROM Course c
            WHERE (:status IS NULL OR c.status = :status)
              AND (
                  :keyword IS NULL
                  OR LOWER(c.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
              )
            """)
    Page<Course> searchCourses(
            @Param("status") CourseStatus status,
            @Param("keyword") String keyword,
            Pageable pageable
    );
}