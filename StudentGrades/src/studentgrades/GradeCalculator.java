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
 * Handles grade calculations.
 */
public class GradeCalculator {
//OpenAI (2023)
    // Calculate average grade
    public static double calculateAverage(Student student) {
        int[] grades = student.getGrades();
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return (double) sum / grades.length;
    }

    // Determine result based on average
    public static String determineResult(double average) {
        if (average >= 75) return "Distinction";
        else if (average >= 50) return "Pass";
        else return "Fail";
    }
}

