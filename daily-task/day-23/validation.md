# Day 23 – AI Output Validation

## Objective
To generate Java Stream pipelines and SQL reports using AI assistance and validate their correctness using sample data.

## 1. Java Stream API Validation

### Task 1 – Filter Students

- Requirement: Find students who scored above 75.
- Validation: Checked the filtering condition using sample marks.
- Result: Correct output received.
- Status: Verified.

### Task 2 – Average Marks

- Requirement: Calculate the average marks of students.
- Validation: Compared the Stream API result with the manually calculated average.
- Expected average: 76.0
- Result: Correct output received.
- Status: Verified.

### Task 3 – Convert Student Data into a Map

- Requirement: Convert student names and marks into a Map.
- AI-generated issue: Used `Collectors.toMap()` without handling duplicate student names.
- Validation: Tested with two students having the same name. The program threw an IllegalStateException due to duplicate keys.
- Correction: Used `Collectors.groupingBy()` with `Collectors.mapping()` to group multiple marks under the same student name.
- Status: Verified.

## 2. SQL Validation

### Task 1 – Student and Department JOIN

- Requirement: Display student names with department names.
- Validation: Checked whether all six student records were correctly matched with their departments.
- Result: Correct output received.
- Status: Verified.

### Task 2 – Department-wise Average Marks

- Requirement: Calculate the average marks for each department.
- Validation: Compared SQL aggregation results with manually calculated averages.
- Expected results:
  - CSE: 78.33
  - AIML: 75.00
  - IT: 75.00
- Result: Correct output received.
- Status: Verified.

### Task 3 – Department Student Count

- Requirement: Display departments having more than zero students.
- AI-generated issue: Used `COUNT(*)` with a LEFT JOIN, which counted an unmatched department row as one student.
- Validation: Tested using ECE, which has no students. The incorrect query returned ECE with a count of 1.
- Correction: Replaced `COUNT(*)` with `COUNT(s.student_id)` to count only actual student records.
- Status: Verified.