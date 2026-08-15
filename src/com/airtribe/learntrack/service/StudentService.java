package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import java.util.ArrayList;

public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();

    public ArrayList<Student> getAllStudents()
    {
        return students;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void listStudents()
    {
        for(Student student : students)
        {
            System.out.println(
                    "ID: " + student.getId()
                            + " | Name: " + student.getDisplayName()
                            + " | Batch: " + student.getBatch()
                            + " | Active: " + student.isActive()
            );
        }
    }

    public Student findStudentById(int id) {

        for (Student student : students) {

            if (student.getId() == id) {
                return student;
            }

        }

        return null;
    }

    public void deactivateStudent(int id) {

        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        student.setActive(false);

        System.out.println("Student deactivated successfully.");
    }
}
