package com.example.learningmanagementsystem.Controller;

import com.example.learningmanagementsystem.Api.ApiResponse;
import com.example.learningmanagementsystem.Model.Assignment;
import com.example.learningmanagementsystem.Service.AssignmentService;
import com.example.learningmanagementsystem.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/assignment")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;
    private final CourseService courseService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllAssignments(){
        return ResponseEntity.status(200).body(assignmentService.getAllAssignments());
    }


    @PostMapping("/add")
    public ResponseEntity<?> addAssignment(@RequestBody @Valid Assignment assignment, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isAdded = assignmentService.addAssignment(assignment);
        if (isAdded){
            return ResponseEntity.status(200).body(new ApiResponse("Assignment added"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Course not found"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAssignment(@PathVariable String id, @RequestBody @Valid Assignment assignment, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdated = assignmentService.updateAssignment(id, assignment);
        if (isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Assignment updated"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Assignment not found"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAssignment(@PathVariable String id){
        boolean isDeleted = assignmentService.deleteAssignment(id);
        if (isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Assignment deleted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Assignment not found"));
    }


    @PutMapping("/submit/{id}")
    public ResponseEntity<?> submitAssignment(@PathVariable String id){
        String result = assignmentService.submitAssignment(id);
        if (result.equals("Assignment submitted")){
            return ResponseEntity.status(200).body(new ApiResponse(result));
        }
        return ResponseEntity.status(400).body(new ApiResponse(result));
    }


    @GetMapping("/course/{courseId}")
    public ResponseEntity<?> getAssignmentsByCourse(@PathVariable String courseId){
        if (courseService.getCourseById(courseId) == null){
            return ResponseEntity.status(400).body(new ApiResponse("Course not found"));
        }
        return ResponseEntity.status(200).body(assignmentService.getAssignmentsByCourse(courseId));
    }
}