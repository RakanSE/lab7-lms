package com.example.learningmanagementsystem.Controller;

import com.example.learningmanagementsystem.Api.ApiResponse;
import com.example.learningmanagementsystem.Model.Course;
import com.example.learningmanagementsystem.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllCourses(){
        return ResponseEntity.status(200).body(courseService.getAllCourses());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@RequestBody @Valid Course course, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        courseService.addCourse(course);
        return ResponseEntity.status(200).body(new ApiResponse("Course added"));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable String id, @RequestBody @Valid Course course, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdated = courseService.updateCourse(id, course);
        if (isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Course updated"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Course not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable String id){
        boolean isDeleted = courseService.deleteCourse(id);
        if (isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Course deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Course not found"));
    }


    @PutMapping("/enroll/{id}")
    public ResponseEntity<?> enrollStudent(@PathVariable String id){
        String result = courseService.enrollStudent(id);
        if (result.equals("Student enrolled")){
            return ResponseEntity.status(200).body(new ApiResponse(result));
        }
        return ResponseEntity.status(400).body(new ApiResponse(result));
    }


    @GetMapping("/available")
    public ResponseEntity<?> getAvailableCourses(){
        return ResponseEntity.status(200).body(courseService.getAvailableCourses());
    }
}