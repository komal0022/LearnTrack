package com.airtribe.learntrack.service;

import java.util.ArrayList;
import com.airtribe.learntrack.entity.Enrollment;

public class EnrollmentService {

    private ArrayList<Enrollment> enrollments = new ArrayList<>();

    public void addEnrollment(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    public void listEnrollments()
    {
        if(enrollments.isEmpty())
        {
            System.out.println("No enrollments found.");
            return;
        }

        for(Enrollment enrollment : enrollments)
        {
            System.out.println(
                    "ID: " + enrollment.getId()
                            + " | Student ID: " + enrollment.getStudentId()
                            + " | Course ID: " + enrollment.getCourseId()
                            + " | Date: " + enrollment.getEnrollmentDate()
                            + " | Status: " + enrollment.getStatus()
            );
        }
    }

    public Enrollment findEnrollmentById(int id)
    {
        for(Enrollment enrollment : enrollments)
        {
            if(enrollment.getId() == id)
            {
                return enrollment;
            }
        }

        return null;
    }

    public void markEnrollmentCompleted(int id)
    {
        Enrollment enrollment = findEnrollmentById(id);

        if(enrollment != null)
        {
            enrollment.setStatus("COMPLETED");
            System.out.println("Enrollment marked as completed.");
        }
        else
        {
            System.out.println("Enrollment not found.");
        }
    }

    public void markEnrollmentCancelled(int id)
    {
        Enrollment enrollment = findEnrollmentById(id);

        if(enrollment != null)
        {
            enrollment.setStatus("CANCELLED");
            System.out.println("Enrollment marked as cancelled.");
        }
        else
        {
            System.out.println("Enrollment not found.");
        }
    }
}
