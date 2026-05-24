package Q5;
class Lecturer {
    private String lecturerName;
    private String courseTeaching;

    public String getLecturerName() {
        return lecturerName;
    }

    public void setLecturerName(String lecturerName) {
        this.lecturerName = lecturerName;
    }

    public String getCourseTeaching() {
        return courseTeaching;
    }

    public void setCourseTeaching(String courseTeaching) {
        this.courseTeaching = courseTeaching;
    }
}

class Course {
    private String courseName;
    private String courseCode;
    private Lecturer lecturer;

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public Lecturer getLecturer() {
        return lecturer;
    }

    public void setLecturer(Lecturer lecturer) {
        this.lecturer = lecturer;
    }
}

class Student {
    private String studentName;
    private String degreeName;
    private String courseFollowing;

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getDegreeName() {
        return degreeName;
    }

    public void setDegreeName(String degreeName) {
        this.degreeName = degreeName;
    }

    public String getCourseFollowing() {
        return courseFollowing;
    }

    public void setCourseFollowing(String courseFollowing) {
        this.courseFollowing = courseFollowing;
    }
}


public class Q5 {
    public static void main(String[] args) {

        Lecturer lec = new Lecturer();
        lec.setLecturerName("Mr. Kesavan");
        lec.setCourseTeaching("OOP with Java");

        Course course = new Course();
        course.setCourseName("Object Oriented Programming");
        course.setCourseCode("ICT123");
        course.setLecturer(lec);

        Student stu = new Student();
        stu.setStudentName("Sachintha");
        stu.setDegreeName("BICT");
        stu.setCourseFollowing("OOP with Java");

        System.out.println("Course Name: " + course.getCourseName());
        System.out.println("Course Code: " + course.getCourseCode());
        System.out.println("Lecturer: " + course.getLecturer().getLecturerName());

        System.out.println("Student Name: " + stu.getStudentName());
        System.out.println("Degree: " + stu.getDegreeName());
        System.out.println("Course Following: " + stu.getCourseFollowing());
    }
}
