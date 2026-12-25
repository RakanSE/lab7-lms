package com.example.learningmanagementsystem.Service;

import com.example.learningmanagementsystem.Model.Assignment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class AssignmentService {

    private final CourseService courseService;

    ArrayList<Assignment> assignments = new ArrayList<>();

    public ArrayList<Assignment> getAllAssignments(){
        return assignments;
    }

    public boolean addAssignment(Assignment assignment){
        if (courseService.getCourseById(assignment.getCourseId()) == null){
            return false;
        }
        assignment.setIsSubmitted(false);
        assignments.add(assignment);
        return true;
    }

    public boolean updateAssignment(String id, Assignment assignment){
        for (int i = 0; i < assignments.size(); i++){
            if (assignments.get(i).getId().equals(id)){
                assignments.set(i, assignment);
                return true;
            }
        }
        return false;
    }

    public boolean deleteAssignment(String id){
        for (int i = 0; i < assignments.size(); i++){
            if (assignments.get(i).getId().equals(id)){
                assignments.remove(i);
                return true;
            }
        }
        return false;
    }

    public String submitAssignment(String id){
        for (Assignment assignment : assignments){
            if (assignment.getId().equals(id)){
                if (assignment.getIsSubmitted()){
                    return "Assignment already submitted";
                }
                if (assignment.getDueDate().isBefore(LocalDate.now())){
                    return "Deadline has passed";
                }
                assignment.setIsSubmitted(true);
                return "Assignment submitted";
            }
        }
        return "Assignment not found";
    }

    public ArrayList<Assignment> getAssignmentsByCourse(String courseId){
        ArrayList<Assignment> result = new ArrayList<>();
        for (Assignment assignment : assignments){
            if (assignment.getCourseId().equals(courseId)){
                result.add(assignment);
            }
        }
        return result;
    }
}