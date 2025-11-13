package Student;
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private double grade;

    public Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public double getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return name + " - " + grade;
    }
}

public class StudentGradeAnalyzer {
    private ArrayList<Student> students = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    
    public void addStudent() {
        System.out.print("Enter student name: ");
        String name = sc.nextLine();
        System.out.print("Enter grade: ");
        double grade = sc.nextDouble();
        sc.nextLine(); // consume newline
        students.add(new Student(name, grade));
        System.out.println("✅ Student added successfully!");
    }

    
    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students added yet.");
            return;
        }
        System.out.println("\n--- Student Grades ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }


    public void showAverage() {
        if (students.isEmpty()) {
            System.out.println("No students to calculate average.");
            return;
        }
        double sum = 0;
        for (Student s : students) {
            sum += s.getGrade();
        }
        System.out.println("Average Grade: " + (sum / students.size()));
    }

    
    public void showHighest() {
        if (students.isEmpty()) {
            System.out.println("No students to analyze.");
            return;
        }
        double max = students.get(0).getGrade();
        String topStudent = students.get(0).getName();
        for (Student s : students) {
            if (s.getGrade() > max) {
                max = s.getGrade();
                topStudent = s.getName();
            }
        }
        System.out.println("Highest Grade: " + max + " (" + topStudent + ")");
    }

    
    public void showLowest() {
        if (students.isEmpty()) {
            System.out.println("No students to analyze.");
            return;
        }
        double min = students.get(0).getGrade();
        String lowStudent = students.get(0).getName();
        for (Student s : students) {
            if (s.getGrade() < min) {
                min = s.getGrade();
                lowStudent = s.getName();
            }
        }
        System.out.println("Lowest Grade: " + min + " (" + lowStudent + ")");
    }

    
    public void searchStudent() {
        if (students.isEmpty()) {
            System.out.println("No students to search.");
            return;
        }
        System.out.print("Enter name to search: ");
        String name = sc.nextLine();
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                System.out.println("Found: " + s);
                return;
            }
        }
        System.out.println("Student not found.");
    }

  
    public void menu() {
        int choice;
        do {
            System.out.println("\n===== Student Grade Analyzer =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Show Average Grade");
            System.out.println("4. Show Highest Grade");
            System.out.println("5. Show Lowest Grade");
            System.out.println("6. Search Student");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> displayStudents();
                case 3 -> showAverage();
                case 4 -> showHighest();
                case 5 -> showLowest();
                case 6 -> searchStudent();
                case 0 -> System.out.println("Exiting program... Goodbye!");
                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
    }

  
    public static void main(String[] args) {
        StudentGradeAnalyzer app = new StudentGradeAnalyzer();
        app.menu();
    }
}
