package DAO_Pattern;
import java.util.*;

public interface StudentDAO {

    boolean insertStudent(Student student);

    Student getStudentById(int id);

    List<Student> getAllStudents();

    boolean updateStudent(Student student);

    boolean deleteStudent(int id);
}
