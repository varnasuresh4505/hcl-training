package com.assignment;
public class MarksCalculator 
{
    public double calculateAverage(int mark1, int mark2, int mark3) 
    {
        int total = mark1 + mark2 + mark3;

        return total / 2.0;
    }
    public String calculateGrade(double average) 
    {
        if(average >= 90) 
        {
            return "A";
        } 
        else if(average >= 75) 
        {
            return "B";
        } 
        else if(average >= 50) 
        {
            return "C";
        } 
        else 
        {
            return "Fail";
        }
    }
    public static void main(String[] args) 
    {
        MarksCalculator calculator = new MarksCalculator();
        double average = calculator.calculateAverage(80, 70, 90);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + calculator.calculateGrade(average));
    }
}
