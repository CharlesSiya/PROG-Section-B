/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentgrades;

/**
 *
 * @author lab_services_student
 */

/**
 * Represents a student and stores their information and grades.
 */
public class Student {
    private String name;
    private String surname;
    private String studentNumber;
    private int[] grades;

    // Constructor
    public Student(String name, String surname, String studentNumber, int numSubjects) {
        this.name = name;
        this.surname = surname;
        this.studentNumber = studentNumber;
        this.grades = new int[numSubjects];
    }

    // Getters
    public String getName() { return name; }
    public String getSurname() { return surname; }
    public String getStudentNumber() { return studentNumber; }
    public int[] getGrades() { return grades; }

    // Set grade at specific index
    public void setGrade(int index, int grade) {
        if (index >= 0 && index < grades.length && grade >= 0 && grade <= 100) {
            grades[index] = grade;
        }
    }
}
