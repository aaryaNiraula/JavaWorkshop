package marks;

import java.util.*;

public class MarksDAO {
    public boolean addMarks(Marks m) { return true; }
    public boolean updateMarks(Marks m) { return true; }
    public Marks getMarks(int studentId, int courseId) { return null; }
    public List<Marks> getMarksByStudent(int studentId) {
        return new ArrayList<>();
    }
}