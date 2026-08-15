package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import java.util.ArrayList;

public class CourseService {

    private ArrayList<Course> courses = new ArrayList<>();

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void listCourses() {

        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        for (Course course : courses) {
            System.out.println(
                    "ID: " + course.getId()
                            + " | Course Name: " + course.getCourseName()
                            + " | Duration: " + course.getDurationInWeeks()
                            + " weeks"
                            + " | Active: " + course.isActive()
            );
        }
    }

    public Course findCourseById(int id) {

        for (Course course : courses) {

            if (course.getId() == id) {
                return course;
            }

        }

        return null;
    }

    public void deactivateCourse(int id) {

        Course course = findCourseById(id);

        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        course.setActive(false);

        System.out.println("Course deactivated successfully.");
    }
}
