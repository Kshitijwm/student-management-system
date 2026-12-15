import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileManager {

// Save students
public void saveStudents(ArrayList<Student> students) {

    try (FileWriter writer = new FileWriter("students.txt")) {

        for (Student s : students) {

            writer.write(
                s.getStudentId() + "," +
                s.getStudentName() + "," +
                s.getAge() + "," +
                s.getCourse() + "\n"
            );
        }

        System.out.println("Students saved successfully!");

    } catch (IOException e) {

        System.out.println("Error saving student data!");
    }
}
public ArrayList<Student> loadStudents() {

    ArrayList<Student> students = new ArrayList<>();

    try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split(",");

            if (data.length != 4) {
                System.out.println("Skipping invalid student record.");
                continue;
            }

            try {
                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                String course = data[3];

                if (id <= 0 || name.trim().isEmpty() ||
                    age <= 0 || course.trim().isEmpty()) {

                    System.out.println("Skipping invalid student data.");
                    continue;
                }

                Student s = new Student(id, name, age, course);

                students.add(s);

            } catch (NumberFormatException e) {
                System.out.println("Skipping invalid student data.");
            }
        }

        System.out.println("Students loaded successfully!");

    } catch (IOException e) {

        System.out.println("No saved student data found.");
    }

    return students;
}

}