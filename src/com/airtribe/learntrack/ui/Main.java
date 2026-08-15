package com.airtribe.learntrack.ui;

import java.util.Scanner;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.util.IdGenerator;

public class Main
{
    public static void main(String[] args)
    {
        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        Scanner sc = new Scanner(System.in);


        boolean running = true;

        while(running)
        {

            System.out.println("\n===== LearnTrack =====");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice)
            {
                case 1:

                    System.out.println("\n--- Student Management ---");
                    System.out.println("1. Add Student");
                    System.out.println("2. View All Students");
                    System.out.println("3. Search Student By Id");
                    System.out.println("4. Deactivate Student");

                    int studentChoice = sc.nextInt();
                    sc.nextLine();

                    switch(studentChoice)
                    {
                        case 1:
                            System.out.print("Enter First Name: ");
                            String firstName = sc.nextLine();

                            System.out.print("Enter Last Name: ");
                            String lastName = sc.nextLine();

                            System.out.print("Enter Email: ");
                            String email = sc.nextLine();

                            System.out.print("Enter Batch: ");
                            String batch = sc.nextLine();
                            Student student = new Student(
                                    IdGenerator.getNextStudentId(),
                                    firstName,
                                    lastName,
                                    email,
                                    batch,
                                    true
                            );

                            studentService.addStudent(student);
                            System.out.println("Student Added Successfully!");
                            break;

                        case 2:
                            studentService.listStudents();
                            break;

                        case 3:

                            System.out.print("Enter Student ID: ");
                            int id = sc.nextInt();

                            Student foundStudent = studentService.findStudentById(id);

                            if(foundStudent != null)
                            {
                                System.out.println(foundStudent.getDisplayName());
                            }
                            else
                            {
                                System.out.println("Student Not Found");
                            }

                            break;

                        case 4:
                            System.out.print("Enter Student ID: ");
                            int studentId = sc.nextInt();

                            studentService.deactivateStudent(studentId);

                            break;

                        default:
                            System.out.println("Invalid Choice");
                    }

                    break;

                case 2:

                    System.out.println("\n--- Course Management ---");
                    System.out.println("1. Add Course");
                    System.out.println("2. View All Courses");
                    System.out.println("3. Search Course By Id");
                    System.out.println("4. Deactivate Course");

                    int courseChoice = sc.nextInt();
                    sc.nextLine();

                    switch(courseChoice)
                    {
                        case 1:
                            System.out.println("Add Course");
                            System.out.print("Enter Course Name: ");
                            String courseName = sc.nextLine();

                            System.out.print("Enter Description: ");
                            String description = sc.nextLine();

                            System.out.print("Enter Duration (Weeks): ");
                            int durationInWeeks = sc.nextInt();
                            sc.nextLine();

                            Course course = new Course(
                                    IdGenerator.getNextCourseId(),
                                    courseName,
                                    description,
                                    durationInWeeks,
                                    true
                            );
                            courseService.addCourse(course);

                            System.out.println("Course Added Successfully!");
                            break;

                        case 2:
                            courseService.listCourses();
                            break;

                        case 3:
                            System.out.print("Enter Course ID: ");
                            int courseId = sc.nextInt();

                            Course foundCourse = courseService.findCourseById(courseId);

                            if(foundCourse != null)
                            {
                                System.out.println("Course Found");
                                System.out.println(foundCourse.getCourseName());
                            }
                            else
                            {
                                System.out.println("Course Not Found");
                            }
                            break;

                        case 4:
                            System.out.print("Enter Course ID: ");
                            int searchCourseId = sc.nextInt();

                            courseService.deactivateCourse(searchCourseId);
                            break;

                        default:
                            System.out.println("Invalid Choice");
                    }

                    break;
                case 3:

                    System.out.println("\n--- Enrollment Management ---");
                    System.out.println("1. Enroll Student");
                    System.out.println("2. View All Enrollments");
                    System.out.println("3. Mark Enrollment Completed");
                    System.out.println("4. Mark Enrollment Cancelled");

                    int enrollmentChoice = sc.nextInt();
                    sc.nextLine();

                    switch(enrollmentChoice)
                    {
                        case 1:
                            System.out.print("Enter Student ID: ");
                            int studentId = sc.nextInt();

                            System.out.print("Enter Course ID: ");
                            int courseId = sc.nextInt();

                            sc.nextLine();

                            Enrollment enrollment = new Enrollment(
                                    IdGenerator.getNextEnrollmentId(),
                                    studentId,
                                    courseId,
                                    "2026-08-15",
                                    "ACTIVE"
                            );

                            enrollmentService.addEnrollment(enrollment);

                            System.out.println("Enrollment Added Successfully!");
                            break;

                        case 2:
                            enrollmentService.listEnrollments();
                            break;

                        case 3:

                            System.out.print("Enter Enrollment ID: ");
                            int enrollmentId = sc.nextInt();

                            enrollmentService.markEnrollmentCompleted(enrollmentId);

                            break;

                        case 4:

                            System.out.print("Enter Enrollment ID: ");
                            int cancelEnrollmentId = sc.nextInt();

                            enrollmentService.markEnrollmentCancelled(cancelEnrollmentId);

                            break;

                        default:
                            System.out.println("Invalid Choice");
                    }

                    break;

                case 4:
                    running = false;
                    System.out.println("Good Bye");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }


    }
}