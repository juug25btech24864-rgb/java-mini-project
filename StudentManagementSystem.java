import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String studentId;
    private String name;
    private int age;
    private String course;

    public Student(String studentId, String name, int age, String course) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getCourse() { return course; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setCourse(String course) { this.course = course; }

    @Override
    public String toString() {
        return "ID: " + studentId + " | Name: " + name + " | Age: " + age + " | Course: " + course;
    }
}

public class StudentManagementSystem {
    private ArrayList<Student> studentList;
    private Scanner scanner;

    public StudentManagementSystem() {
        this.studentList = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add a new student");
            System.out.println("2. View all students");
            System.out.println("3. Update student details");
            System.out.println("4. Delete a student");
            System.out.println("5. Search for a student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewAllStudents(); break;
                case 3: updateStudent(); break;
                case 4: deleteStudent(); break;
                case 5: searchStudent(); break;
                case 6: 
                    System.out.println("Exiting the system. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please choose a valid option (1-6).");
            }
        }
    }

    private void addStudent() {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();
        
        if (id.isEmpty()) {
            System.out.println("Student ID cannot be empty.");
            return;
        }

        // Check if ID already exists
        if (findStudentById(id) != null) {
            System.out.println("A student with this ID already exists.");
            return;
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Age: ");
        int age;
        try {
            age = Integer.parseInt(scanner.nextLine().trim());
            if (age <= 0) {
                System.out.println("Age must be a positive number.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid age format. Student not added.");
            return;
        }

        System.out.print("Enter Course: ");
        String course = scanner.nextLine().trim();

        studentList.add(new Student(id, name, age, course));
        System.out.println("Student added successfully!");
    }

    private void viewAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No student records found.");
        } else {
            System.out.println("\n--- All Student Records ---");
            for (Student s : studentList) {
                System.out.println(s);
            }
            System.out.println("---------------------------");
        }
    }

    private void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        String id = scanner.nextLine().trim();
        Student s = findStudentById(id);

        if (s == null) {
            System.out.println("Student with ID " + id + " not found.");
            return;
        }

        System.out.print("Enter new Name (leave blank to keep current: " + s.getName() + "): ");
        String name = scanner.nextLine().trim();
        if (!name.isEmpty()) {
            s.setName(name);
        }

        System.out.print("Enter new Age (leave blank to keep current: " + s.getAge() + "): ");
        String ageStr = scanner.nextLine().trim();
        if (!ageStr.isEmpty()) {
            try {
                int age = Integer.parseInt(ageStr);
                if (age > 0) {
                    s.setAge(age);
                } else {
                    System.out.println("Age must be positive. Keeping previous age.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid age format. Keeping previous age.");
            }
        }

        System.out.print("Enter new Course (leave blank to keep current: " + s.getCourse() + "): ");
        String course = scanner.nextLine().trim();
        if (!course.isEmpty()) {
            s.setCourse(course);
        }

        System.out.println("Student details updated successfully!");
    }

    private void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        String id = scanner.nextLine().trim();
        Student s = findStudentById(id);

        if (s == null) {
            System.out.println("Student with ID " + id + " not found.");
        } else {
            studentList.remove(s);
            System.out.println("Student deleted successfully!");
        }
    }

    private void searchStudent() {
        System.out.print("Enter Student ID to search: ");
        String id = scanner.nextLine().trim();
        Student s = findStudentById(id);

        if (s == null) {
            System.out.println("Student with ID " + id + " not found.");
        } else {
            System.out.println("Student Found:");
            System.out.println(s);
        }
    }

    private Student findStudentById(String id) {
        for (Student s : studentList) {
            if (s.getStudentId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        StudentManagementSystem system = new StudentManagementSystem();
        system.start();
    }
}
