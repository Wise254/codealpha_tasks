import java.util.ArrayList;
import java.util.Collections;
import java.util.InputMismatchException;
import java.util.Scanner;

public class StudentGradeManager {
    
    static class Student {
        private String name;
        private int id;
        private ArrayList<Double> grades;
        
        public Student(String name, int id) {
            this.name = name;
            this.id = id;
            this.grades = new ArrayList<>();
        }
        
        public void addGrade(double grade) {
            if (grade >= 0 && grade <= 100) {
                grades.add(grade);
            } else {
                System.out.println("Invalid grade! Grade must be between 0 and 100.");
            }
        }
        
        public double calculateAverage() {
            if (grades.isEmpty()) return 0;
            
            double sum = 0;
            for (double grade : grades) {
                sum += grade;
            }
            return sum / grades.size();
        }
        
        public double getHighestGrade() {
            if (grades.isEmpty()) return 0;
            return Collections.max(grades);
        }
        
        public double getLowestGrade() {
            if (grades.isEmpty()) return 0;
            return Collections.min(grades);
        }
        
        public String getName() { return name; }
        public int getId() { return id; }
        public ArrayList<Double> getGrades() { return grades; }
        
        @Override
        public String toString() {
            return String.format("ID: %d, Name: %s, Grades: %s, Average: %.2f, Highest: %.2f, Lowest: %.2f",
                               id, name, grades, calculateAverage(), getHighestGrade(), getLowestGrade());
        }
    }
    
    private ArrayList<Student> students;
    private Scanner scanner;
    
    public StudentGradeManager() {
        students = new ArrayList<>();
        scanner = new Scanner(System.in);
    }
    
    public void addStudent() {
        try {
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();
            
            System.out.print("Enter student ID: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            // Check if ID already exists
            for (Student student : students) {
                if (student.getId() == id) {
                    System.out.println("Student with this ID already exists!");
                    return;
                }
            }
            
            Student student = new Student(name, id);
            students.add(student);
            System.out.println("Student added successfully!");
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a valid ID (number).");
            scanner.nextLine(); // Clear invalid input
        }
    }
    
    public void addGradeToStudent() {
        if (students.isEmpty()) {
            System.out.println("No students available. Please add students first.");
            return;
        }
        
        try {
            System.out.print("Enter student ID: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            Student student = findStudentById(id);
            if (student == null) {
                System.out.println("Student not found!");
                return;
            }
            
            System.out.print("Enter grade (0-100): ");
            double grade = scanner.nextDouble();
            scanner.nextLine(); // Consume newline
            
            student.addGrade(grade);
            System.out.println("Grade added successfully!");
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter valid numbers.");
            scanner.nextLine(); // Clear invalid input
        }
    }
    
    public void displayStudentReport() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }
        
        System.out.println("\n=== STUDENT GRADE REPORT ===");
        System.out.println("Total Students: " + students.size());
        System.out.println("=" .repeat(60));
        
        for (Student student : students) {
            System.out.println(student);
        }
        
        // Display class statistics
        displayClassStatistics();
    }
    
    public void displayClassStatistics() {
        if (students.isEmpty()) {
            System.out.println("No students available for statistics.");
            return;
        }
        
        double classTotal = 0;
        double classHighest = 0;
        double classLowest = 100;
        int totalGrades = 0;
        
        for (Student student : students) {
            double avg = student.calculateAverage();
            classTotal += avg;
            
            if (student.getHighestGrade() > classHighest) {
                classHighest = student.getHighestGrade();
            }
            
            if (!student.getGrades().isEmpty() && student.getLowestGrade() < classLowest) {
                classLowest = student.getLowestGrade();
            }
            
            totalGrades += student.getGrades().size();
        }
        
        double classAverage = classTotal / students.size();
        
        System.out.println("\n=== CLASS STATISTICS ===");
        System.out.printf("Class Average: %.2f%n", classAverage);
        System.out.printf("Highest Grade in Class: %.2f%n", classHighest);
        System.out.printf("Lowest Grade in Class: %.2f%n", classLowest);
        System.out.printf("Total Grades Recorded: %d%n", totalGrades);
    }
    
    private Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }
    
    public void displayMenu() {
        System.out.println("\n=== STUDENT GRADE MANAGEMENT SYSTEM ===");
        System.out.println("1. Add Student");
        System.out.println("2. Add Grade to Student");
        System.out.println("3. View All Students Report");
        System.out.println("4. View Class Statistics");
        System.out.println("5. Exit");
        System.out.print("Enter your choice (1-5): ");
    }
    
    public void run() {
        int choice = 0;
        
        do {
            try {
                displayMenu();
                if (scanner.hasNextInt()) {
                    choice = scanner.nextInt();
                    scanner.nextLine(); // Consume newline
                    
                    switch (choice) {
                        case 1:
                            addStudent();
                            break;
                        case 2:
                            addGradeToStudent();
                            break;
                        case 3:
                            displayStudentReport();
                            break;
                        case 4:
                            displayClassStatistics();
                            break;
                        case 5:
                            System.out.println("Thank you for using Student Grade Manager!");
                            break;
                        default:
                            System.out.println("Invalid choice! Please enter a number between 1-5.");
                    }
                } else {
                    System.out.println("Invalid input! Please enter a number.");
                    scanner.nextLine(); // Clear invalid input
                }
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
                scanner.nextLine(); // Clear any remaining input
            }
        } while (choice != 5);
        
        scanner.close();
    }
    
    public static void main(String[] args) {
        StudentGradeManager manager = new StudentGradeManager();
        manager.run();
    }
}