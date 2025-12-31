package student;

import java.util.*;

public class StudentDAO {

    public boolean addStudent(Student s) { return true; }
    public boolean updateStudent(Student s) { return true; }
    public boolean deleteStudent(int studentId) { return true; }
    public Student getStudentById(int id) { return null; }
    public List<Student> getAllStudents() { return new ArrayList<>(); }
}
