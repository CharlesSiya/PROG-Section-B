/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lab_services_student
 */


import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class StudentTest {

    @Test
    void testAverageCalculation() {
        Student student = new Student("John", "Doe", "S12345", 3);
        student.setGrade(0, 80);
        student.setGrade(1, 70);
        student.setGrade(2, 90);
        double average = GradeCalculator.calculateAverage(student);
        assertEquals(80.0, average);
    }

    @Test
    void testResultDistinction() {
        assertEquals("Distinction", GradeCalculator.determineResult(80));
    }

    @Test
    void testResultPass() {
        assertEquals("Pass", GradeCalculator.determineResult(60));
    }

    @Test
    void testResultFail() {
        assertEquals("Fail", GradeCalculator.determineResult(40));
    }
}
