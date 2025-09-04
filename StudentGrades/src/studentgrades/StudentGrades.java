/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentgrades;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class StudentGrades {
    
        public class Main {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            ArrayList<Student> students = new ArrayList<>();
            boolean running = true;

            while (running) {
                System.out.println("\n=== Student Grades Management System ===");
                System.out.println("1. Add a new student");
                System.out.println("2. View all student reports");
                System.out.println("3. Exit");
                System.out.print("Select an option: ");
                int choice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        addStudent(scanner, students);
                        break;
                    case 2:
                        displayReports(students);
                        break;
                    case 3:
                        System.out.println("Exiting program. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }
            scanner.close();
        }
        //(Farrell, 2023)
        // Add a new student
        public static void addStudent(Scanner scanner, ArrayList<Student> students) {
            System.out.print("Enter student's first name: ");
            String name = scanner.nextLine();
            System.out.print("Enter student's surname: ");
            String surname = scanner.nextLine();
            System.out.print("Enter student's number: ");
            String studentNumber = scanner.nextLine();
            System.out.print("Enter number of subjects: ");
            int numSubjects = scanner.nextInt();
            scanner.nextLine();

            Student student = new Student(name, surname, studentNumber, numSubjects);

            for (int i = 0; i < numSubjects; i++) {
                int grade;
                while (true) {
                    System.out.print("Enter grade for subject " + (i + 1) + " (0-100): ");
                    grade = scanner.nextInt();
                    if (grade >= 0 && grade <= 100) break;
                    System.out.println("Invalid grade. Must be 0-100.");
                }
                student.setGrade(i, grade);
            }
            students.add(student);
            System.out.println("Student added successfully!");
        }

        // Display all student reports
        public static void displayReports(ArrayList<Student> students) {
            if (students.isEmpty()) {
                System.out.println("No students added yet.");
                return;
            }
            System.out.println("\n--- All Student Reports ---");
            for (Student student : students) {
                double avg = GradeCalculator.calculateAverage(student);
                String result = GradeCalculator.determineResult(avg);
                System.out.println("\nName: " + student.getName() + " " + student.getSurname());
                System.out.println("Student Number: " + student.getStudentNumber());
                System.out.println("Average Grade: " + avg);
                System.out.println("Result: " + result);
            }
        }
    }

  
}
//Reference List:
//Farrel, J. (2023) Java programming. Boston, MA: Cengage.
//OpenAI. (2023). ChatGPT (Mar 14 version) [Large language model. https://chat.openai.com/chat