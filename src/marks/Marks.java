package marks;

public class Marks {

    private int marksId;
    private int studentId;
    private int courseId;
    private double marks;
    private String grade;

    // Constructor
    public Marks(int marksId, int studentId, int courseId, double marks, String grade) {
        this.marksId = marksId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.marks = marks;
        this.grade = grade;
    }

    // Getters
    public int getMarksId() {
        return marksId;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public double getMarks() {
        return marks;
    }

    public String getGrade() {
        return grade;
    }

    // Setters
    public void setMarks(double marks) {
        this.marks = marks;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}
