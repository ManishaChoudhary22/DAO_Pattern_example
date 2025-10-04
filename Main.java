package DAO_Pattern;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        StudentDAO studentDAO = new StudentDAOimpl();

        // 1. Insert Students
        System.out.println("=== Insert Students ===");
        Student s1 = new Student(11, "Mani", "manisha@.com");
        Student s2 = new Student(2, "Aarav", "aarav@example.com");

        studentDAO.insertStudent(s1);
        studentDAO.insertStudent(s2);

        // 2. Get a Student by ID
        System.out.println("\n=== Get Student By ID ===");
        Student student = studentDAO.getStudentById(2);
        if (student != null) {
            System.out.println("Found: " + student.getName() + " - " + student.getEmail());
        } else {
            System.out.println("Student not found!");
        }

        // 3. Get All Students
        System.out.println("\n=== All Students ===");
        List<Student> students = studentDAO.getAllStudents();
        for (Student s : students) {
            System.out.println(s.getId() + " | " + s.getName() + " | " + s.getEmail());
        }

        // 4. Update Student
        System.out.println("\n=== Update Student ===");
        s1 = new Student(12, "Manisha Choudhary", "manishaC@example.com");
        if (studentDAO.updateStudent(s1)) {
            System.out.println("Student updated!");
        }

        // 5. Delete Student
        System.out.println("\n=== Delete Student ===");
        if (studentDAO.deleteStudent(2)) {
            System.out.println("Student deleted!");
        }

        // Show all again
        System.out.println("\n=== Final Students List ===");
        students = studentDAO.getAllStudents();
        for (Student s : students) {
            System.out.println(s.getId() + " | " + s.getName() + " | " + s.getEmail());
        }
    }
}
