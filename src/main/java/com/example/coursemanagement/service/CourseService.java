package com.example.coursemanagement.service;

import com.example.coursemanagement.model.Course;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class CourseService {

    private final List<Course> courses =
            new ArrayList<>();

    // CREATE
    public Course create(
            Course course
    ) {

        courses.add(course);

        log.info(
                "Tạo khóa học thành công: id={}, courseName={}",
                course.getId(),
                course.getCourseName()
        );

        return course;
    }

    // GET ALL
    public List<Course> getAll() {

        return courses;
    }

    // GET BY ID
    public Course getById(
            Long id
    ) {

        Course course =
                courses.stream()
                        .filter(c ->
                                c.getId().equals(id)
                        )
                        .findFirst()
                        .orElse(null);

        if (course == null) {

            log.warn(
                    "Không tìm thấy Course với id={}",
                    id
            );
        }

        return course;
    }

    // UPDATE
    public Course update(
            Long id,
            Course updatedCourse
    ) {

        Course course = getById(id);

        if (course == null) {

            log.warn(
                    "Không thể update. Course id={} không tồn tại",
                    id
            );

            return null;
        }

        course.setCourseName(
                updatedCourse.getCourseName()
        );

        course.setInstructor(
                updatedCourse.getInstructor()
        );

        course.setDurationHours(
                updatedCourse.getDurationHours()
        );

        course.setFee(
                updatedCourse.getFee()
        );

        log.info(
                "Cập nhật khóa học thành công: id={}",
                id
        );

        return course;
    }

    // DELETE
    public boolean delete(
            Long id
    ) {

        boolean removed =
                courses.removeIf(c ->
                        c.getId().equals(id)
                );

        if (!removed) {

            log.warn(
                    "Không thể xóa. Course id={} không tồn tại",
                    id
            );
        }

        return removed;
    }
}