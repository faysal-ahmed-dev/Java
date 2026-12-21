/* 52.Design a Course class.
• Instance variables: courseName, enrolledStudents.
• Static variable: maxCapacity, the maximum number of students for any course.
• Instance methods: enrollStudent(String studentName), unenrollStudent(String studentName).
• Static method: setMaxCapacity(int capacity), to set the maximum capacity for courses. */

public class Course {
    static int maxCapacity = 100;

    String courseName;
    int enrolledStudents;

    static void setMaxCapacity(int capacity){
        Course.maxCapacity = capacity;
    }

    String[] studentArr;
    void enrollStudent(String studentName){
        studentArr[enrolledStudents] = studentName;
        System.out.println(studentArr[enrolledStudents] + " Added");
        enrolledStudents++;
    }
    void unenrollStudent(String studentName){
        enrolledStudents--;
        System.out.println(studentArr[enrolledStudents] + " Removed");
    }

    Course(String courseName){
        this.courseName = courseName;
        this.enrolledStudents = 0;
        this.studentArr = new String[maxCapacity];
    }


    static void main(String[] args) {
        Course OOP = new Course("OOP");

        System.out.println(OOP.courseName);
        System.out.println(OOP.enrolledStudents);
        System.out.println(Course.maxCapacity);
        OOP.enrollStudent("Srabon");
        System.out.println(OOP.enrolledStudents);
        OOP.unenrollStudent("Srabon");
        System.out.println(OOP.enrolledStudents);
        System.out.println(Course.maxCapacity);
        Course.setMaxCapacity(50);
        System.out.println(Course.maxCapacity);
    }
}
