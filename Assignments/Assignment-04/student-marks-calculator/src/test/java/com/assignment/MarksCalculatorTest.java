package com.assignment;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class MarksCalculatorTest 
{
    @Test
    void testCalculateAverage() 
    {
        MarksCalculator calculator = new MarksCalculator();
        double result = calculator.calculateAverage(80, 70, 90);
        assertEquals(80.0, result);
    }
    @Test
    void testCalculateGrade() 
    {
        MarksCalculator calculator = new MarksCalculator();
        String result = calculator.calculateGrade(85);
        assertEquals("B", result);
    }
}
