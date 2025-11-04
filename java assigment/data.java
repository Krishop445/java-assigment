class student {
    String name;
    int rollno;
    student(String name, int rollno) {
        this.name = name;
        this.rollno = rollno;
    }
    void display() {
        System.out.println("Name: " + name + ", Roll No: " + rollno);
    }
}
class bcastudents extends student {
    int semester;
    bcastudents(String name, int rollno, int semester) {
        super(name, rollno);
        this.semester = semester;
    }
    void display() {
        System.out.println("Name: " + name + ", Roll No: " + rollno + ", Semester: " + semester);
    }
}
public class data {
    public static void main(String[] args) {
        String krish_data = "for exception handling";
        bcastudents[] students = new bcastudents[3];
        students[0] = new bcastudents("Kemi", 101, 2);
        students[1] = new bcastudents("Abhi", 102, 2);
        students[2] = new bcastudents("Krish", 103, 3);
        System.out.println("=== Student Details ===");
        for (int i = 0; i < students.length; i++) {
            students[i].display();
        }
        try {
            System.out.println("\nTrying to access invalid index...");
            System.out.println(students[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception caught: " + e);
        }
        System.out.println("\nProgram executed successfully! - " + krish_data);
    }
}
