import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Scanner;

public class StudentManager {
    ArrayList<Student> student = new ArrayList<>();
    private boolean dataLoaded = false;
    private FileManager fileManager = new FileManager();
    
    //Add student
public void addStudent(Student student){

    for (Student s : this.student) {

        if (s.getStudentId() == student.getStudentId()) {

            System.out.println("Student ID already exists!");
            return;
        }
    }

    this.student.add(student);
    System.out.println("Student added successfully");
    saveStudents();
}
// Save students using FileManager
public void saveStudents() {
    fileManager.saveStudents(student);
}


    // Search student by ID
    public void searchStudent(int id) {

        for (Student s : student) {

            if (s.getStudentId() == id) {

                System.out.println("Student Found!");
                System.out.println("Student ID: " + s.getStudentId());
                System.out.println("Student Name: " + s.getStudentName());
                System.out.println("Age: " + s.getAge());
                System.out.println("Course: " + s.getCourse());

                return;
            }
        }
    
        System.out.println("Student not found.");
    }
    // Update student
public void updateStudent(int id) {

    for (Student s : student) {

        if (s.getStudentId() == id) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter New Name: ");
            String name = sc.nextLine();

            System.out.print("Enter New Course: ");
            String course = sc.nextLine();

            s.setName(name);
            s.setCourse(course);

            System.out.println("Student updated successfully!");
            saveStudents();
            return;
        }
    }

    System.out.println("Student not found.");
}
    //DeleteStudent
    public void deleteStudent(int id) {

    Iterator<Student> iterator = student.iterator();

    while (iterator.hasNext()) {
        Student s = iterator.next();

        if (s.getStudentId() == id) {
            iterator.remove();

            System.out.println("Student deleted successfully!");
            saveStudents();
            return;
        }
    }

    System.out.println("Student not found.");
}

//displayStudents
    public void displayStudents() {

    if (student.isEmpty()) {
        System.out.println("No students found.");
        return;
    }

    for (Student s : student) {

        System.out.println("Student ID: " + s.getStudentId());
        System.out.println("Student Name: " + s.getStudentName());
        System.out.println("Age: " + s.getAge());
        System.out.println("Course: " + s.getCourse());

        System.out.println("----------------------");
    }
}
    // Count total students
public void countStudents() {

    System.out.println("Total Students: " + student.size());


}

// Load students from file
public void loadStudents() {

    if (dataLoaded) {
        System.out.println("Student data already loaded!");
        return;
    }

    student.addAll(fileManager.loadStudents());

    dataLoaded = true;

}

    

    // Sort students by ID
public void sortStudents() {

    Collections.sort(student, (s1, s2) ->
        Integer.compare(s1.getStudentId(), s2.getStudentId())
    );

    System.out.println("Students sorted successfully!");
    displayStudents();
}
}
