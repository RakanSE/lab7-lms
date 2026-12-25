package com.example.learningmanagementsystem.Service;

import com.example.learningmanagementsystem.Model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CourseService {

    ArrayList<Course> courses = new ArrayList<>();

    public ArrayList<Course> getAllCourses(){
        return courses;
    }

    public void addCourse(Course course){
        course.setEnrolledStudents(0);
        course.setIsOpen(true);
        courses.add(course);
    }

    public boolean updateCourse(String id, Course course){
        for (int i = 0; i < courses.size(); i++){
            if (courses.get(i).getId().equals(id)){
                courses.set(i, course);
                return true;
            }
        }
        return false;
    }

    public boolean deleteCourse(String id){
        for (int i = 0; i < courses.size(); i++){
            if (courses.get(i).getId().equals(id)){
                courses.remove(i);
                return true;
            }
        }
        return false;
    }

    public Course getCourseById(String id){
        for (Course course : courses){
            if (course.getId().equals(id)){
                return course;
            }
        }
        return null;
    }

    public String enrollStudent(String id){
        Course course = getCourseById(id);
        if (course == null){
            return "Course not found";
        }
        if (!course.getIsOpen()){
            return "Course is closed";
        }
        if (course.getEnrolledStudents() >= course.getCapacity()){
            return "Course is full";
        }
        course.setEnrolledStudents(course.getEnrolledStudents() + 1);
        if (course.getEnrolledStudents() == course.getCapacity()){
            course.setIsOpen(false);
        }
        return "Student enrolled";
    }

    public ArrayList<Course> getAvailableCourses(){
        ArrayList<Course> result = new ArrayList<>();
        for (Course course : courses){
            if (course.getIsOpen() && course.getEnrolledStudents() < course.getCapacity()){
                result.add(course);
            }
        }
        return result;
    }
}