package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    // Task 2: Global list with 5 static entries
    private static final List<Course> courseList = new ArrayList<>(List.of(
        new Course("CS101", "Introduction to Programming", 3),
        new Course("CS201", "Data Structures", 4),
        new Course("CS301", "Database Management", 3),
        new Course("CS401", "Operating Systems", 4),
        new Course("CS501", "Software Engineering", 3)
    ));

    // Task 3: Get all courses with ResponseEntity
    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        return new ResponseEntity<>(courseList, HttpStatus.OK);
    }

    // Task 4: Get a particular course by courseCode
    @GetMapping("/{courseCode}")
    public ResponseEntity<Course> getCourseByCourseCode(@PathVariable String courseCode) {
        for (Course course : courseList) {
            if (course.getCourseCode().equalsIgnoreCase(courseCode)) {
                return new ResponseEntity<>(course, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // Task 5: Use PathVariable and RequestParam to get a course
    // Example: GET /courses/search/CS101?subjectName=Data Structures
    @GetMapping("/search/{courseCode}")
    public ResponseEntity<Course> getCourseByCodeAndName(
            @PathVariable String courseCode,
            @RequestParam String subjectName) {
        for (Course course : courseList) {
            if (course.getCourseCode().equalsIgnoreCase(courseCode)
                    && course.getSubjectName().equalsIgnoreCase(subjectName)) {
                return new ResponseEntity<>(course, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // Task 6: Post a new course (list becomes 6 entries)
    @PostMapping
    public ResponseEntity<Course> addCourse(@RequestBody Course course) {
        courseList.add(course);
        return new ResponseEntity<>(course, HttpStatus.CREATED);
    }

    // Task 7: Update any one entry by courseCode
    @PutMapping("/{courseCode}")
    public ResponseEntity<Course> updateCourse(
            @PathVariable String courseCode,
            @RequestBody Course updatedCourse) {
        for (int i = 0; i < courseList.size(); i++) {
            if (courseList.get(i).getCourseCode().equalsIgnoreCase(courseCode)) {
                courseList.set(i, updatedCourse);
                return new ResponseEntity<>(updatedCourse, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // Task 8: Remove any one entry (list goes back to 5 entries)
    @DeleteMapping("/{courseCode}")
    public ResponseEntity<String> deleteCourse(@PathVariable String courseCode) {
        boolean removed = courseList.removeIf(
            course -> course.getCourseCode().equalsIgnoreCase(courseCode)
        );
        if (removed) {
            return new ResponseEntity<>("Course " + courseCode + " deleted.", HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
