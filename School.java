package myschool;

class School {
    protected String schoolName;

    School(String schoolName) {
        this.schoolName = schoolName;
        System.out.println("School created");
    }

    void showInfo() {
        System.out.println("This is a school");
    }

    static void type() {
        System.out.println("Schools provide education");
    }
}


class Classroom extends School {
    int roomNumber;

    Classroom(String schoolName, int roomNumber) {
        super(schoolName);
        this.roomNumber = roomNumber;
    }

    void showInfo() {
        super.showInfo();
        System.out.println("Room number: " + roomNumber);
    }
    static void type() {
        System.out.println("Classrooms are inside schools");
    }
}
class Student extends Classroom {
    String studentName;

    Student(String schoolName, int roomNumber, String studentName) {
        super(schoolName, roomNumber);
        this.studentName = studentName;
    }

    void showInfo() {
        System.out.println(studentName + " studies in room " + roomNumber);
    }
}
class Teacher extends School {
    String teacherName;

    Teacher(String schoolName, String teacherName) {
        super(schoolName);
        this.teacherName = teacherName;
    }

    void showInfo() {
        System.out.println(teacherName + " teaches at " + schoolName);
    }
}


final class Rules {
    final void displayRules() {
        System.out.println("Follow classroom rules");
    }
}

public class Main{
    public static void main(String[] args) {

        Classroom c = new Classroom("BITS Collage ", 105);
        c.showInfo();

        System.out.println();

        Student s = new Student("BITS Collage", 105, "Nejma");
        s.showInfo();

        System.out.println();

        Teacher t = new Teacher("BITS Collage", "Mr. Habtamu");
        t.showInfo();

        System.out.println();

        School.type();
        Classroom.type();

        System.out.println();


        Rules r = new Rules();
        r.displayRules();
    }
}