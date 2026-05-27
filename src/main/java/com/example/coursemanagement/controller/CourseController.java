package com.example.coursemanagement.controller;

import com.example.coursemanagement.model.Course;
import com.example.coursemanagement.service.CourseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@Slf4j
public class CourseController {

    private final CourseService courseService;

    // CREATE
    @PostMapping
    public ResponseEntity<?> create(
            @RequestBody Course course
    ) {

        log.info(
                "POST /api/courses"
        );

        try {

            return ResponseEntity.ok(
                    courseService.create(course)
            );

        } catch (RuntimeException e) {

            log.error(
                    "Lỗi tạo Course: {}",
                    e.getMessage()
            );

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<?> getAll() {

        log.info(
                "GET /api/courses"
        );

        return ResponseEntity.ok(
                courseService.getAll()
        );
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable Long id
    ) {

        log.info(
                "GET /api/courses/{}",
                id
        );

        return ResponseEntity.ok(
                courseService.getById(id)
        );
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestBody Course course
    ) {

        log.info(
                "PUT /api/courses/{}",
                id
        );

        try {

            return ResponseEntity.ok(
                    courseService.update(id, course)
            );

        } catch (RuntimeException e) {

            log.error(
                    "Lỗi update Course: {}",
                    e.getMessage()
            );

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(
            @PathVariable Long id
    ) {

        log.info(
                "DELETE /api/courses/{}",
                id
        );

        try {

            return ResponseEntity.ok(
                    courseService.delete(id)
            );

        } catch (RuntimeException e) {

            log.error(
                    "Lỗi delete Course: {}",
                    e.getMessage()
            );

            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }
}