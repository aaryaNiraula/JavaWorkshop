package course;

import java.util.*;

public class EnrollmentDAO {
    public boolean enrollStudent(int studentId, int courseId) { return true; }
    public boolean removeEnrollment(int studentId, int courseId) { return true; }
    public List<Course> getCoursesByStudent(int studentId) {
        return new ArrayList<>();
    }
}
