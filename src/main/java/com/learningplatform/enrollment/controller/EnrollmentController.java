package com.learningplatform.enrollment.controller;

import com.learningplatform.enrollment.dto.*;
import com.learningplatform.enrollment.entity.*;
import com.learningplatform.enrollment.service.EnrollmentService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/enrollments")
public class EnrollmentController {
    private final EnrollmentService enrollmentService;
    public EnrollmentController(EnrollmentService enrollmentService){this.enrollmentService=enrollmentService;}

    @PostMapping
    ResponseEntity<EnrollStudentResponse> enroll(@Valid @RequestBody EnrollStudentRequest r){
        return ResponseEntity.status(HttpStatus.CREATED).body(enrollmentService.enrollStudent(r));
    }

    @GetMapping("/users/{userId}")
    ResponseEntity<List<Enrollment>> userEnrollments(@PathVariable Long userId){
        return ResponseEntity.ok(enrollmentService.getUserEnrollments(userId));
    }

    @PostMapping("/progress")
    ResponseEntity<LessonProgress> lessonComplete(@Valid @RequestBody MarkLessonCompleteRequest r){
        return ResponseEntity.ok(enrollmentService.markLessonComplete(r));
    }

    @GetMapping("/progress/{userId}/{courseId}")
    ResponseEntity<ProgressResponse> progress(@PathVariable Long userId,@PathVariable Long courseId){
        return ResponseEntity.ok(enrollmentService.getProgress(userId,courseId));
    }

    @PostMapping("/complete")
    ResponseEntity<CourseCompletion> complete(@Valid @RequestBody CompleteCourseRequest r){
        return ResponseEntity.ok(enrollmentService.completeCourse(r));
    }
}
