package interfaces;
public interface CourseEnrollmentOperation {
    
    void enrollCourse(String courseCode, int units);
    void dropCourse(String courseCode);
}