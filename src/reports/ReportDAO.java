package reports;

import java.util.*;
import student.Student;
import course.Course;

public class ReportDAO {

    public StudentReport generateStudentReport(int studentId) {
        return new StudentReport();
    }

    public Map<Course, Double> generateCourseAttendanceReport(int courseId) {
        return new HashMap<>();
    }

    public List<Student> getDefaulterList(double minAttendance) {
        return new ArrayList<>();
    }
}