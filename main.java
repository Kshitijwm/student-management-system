import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentManager manager = new 
        StudentManager();
        
        manager.loadStudents();

        int choice = 0;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort Students by ID");
            System.out.println("7. Count Total Students");
            System.out.println("8. Save Students to file");
            System.out.println("9.Exit");

            System.out.print("Enter your choice: ");

if (sc.hasNextInt()) {
    choice = sc.nextInt();
} else {
    System.out.println("Invalid input! Please enter a number.");
    sc.nextLine();
    continue;
}
            switch (choice) {

                case 1:
    System.out.print("Enter Student ID: ");

if (!sc.hasNextInt()) {
    System.out.println("Invalid Student ID! Please enter a number.");
    sc.nextLine();
    break;
}

int id = sc.nextInt();
sc.nextLine();

if (id <= 0) {
    System.out.println("Invalid Student ID! Enter a positive ID.");
    break;
}

    System.out.print("Enter Student Name: ");
String name = sc.nextLine();

if (name.trim().isEmpty()) {
    System.out.println("Student name cannot be empty!");
    break;
}
    System.out.print("Enter Age: ");

if (!sc.hasNextInt()) {
    System.out.println("Invalid Age! Please enter a number.");
    sc.nextLine();
    break;
}

int age = sc.nextInt();
sc.nextLine();

if (age <= 0) {
    System.out.println("Invalid Age!");
    break;
}

    System.out.print("Enter Course: ");
    String course = sc.nextLine();

    if (course.trim().isEmpty()) {
    System.out.println("Student course cannot be empty!");
    break;
}

    Student s = new Student(id, name, age, course);

    manager.addStudent(s);
    break;

                case 2:
                    manager.displayStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();
                    manager.searchStudent(searchId);
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    int updateId = sc.nextInt();
                     manager.updateStudent(updateId);
                     break;

                case 5:
                    System.out.print("Enter Student ID: ");
                    int deleteId = sc.nextInt();
                    manager.deleteStudent(deleteId);
                    break;

                case 6:
                    manager.sortStudents();
                    break;

                case 7:
                   manager.countStudents();
                   break;
                 
                   case 8:
                    manager.saveStudents();

                    case 9:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}