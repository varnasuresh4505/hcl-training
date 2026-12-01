
# Day 11 - AI Integration (Core Java)

## 1. Objective

The objective of this task is to understand how AI coding
assistants generate Java code using vague and specific prompts.
It also helps us critically review AI-generated code and
identify potential coding issues.

## 2. Vague Prompt

### Prompt Given to AI

"Create a Student class in Java."

### Generated File

StudentVague.java

### Observation

- AI generated a basic Student class.
- It included name, age and rollNumber fields.
- It provided a constructor, getters and setters.
- It included a method to display student details.
- It did not include input validation.
- It did not override equals() and hashCode().

## 3. Specific Prompt

### Prompt Given to AI

"Create a Java Student POJO with the following requirements:

1. Use private fields: id (int), name (String),
   and department (String).
2. Create a parameterized constructor.
3. Provide getters and setters.
4. Validate that id is positive and name is not null
   or blank.
5. Override equals() and hashCode() using id.
6. Keep the code simple and beginner-friendly."

### Generated File

StudentSpecific.java

### Observation

- AI generated the required id, name and department fields.
- All fields were private.
- It included a parameterized constructor.
- It provided getters and setters.
- It included validation for ID and name.
- It implemented equals() and hashCode() based on ID.

## 4. Comparison Between Vague and Specific Prompts

| Feature | Vague Prompt | Specific Prompt |
|---|---|---|
| Fields | name, age, rollNumber | id, name, department |
| Encapsulation | Yes | Yes |
| Constructor | Yes | Yes |
| Getters and Setters | Yes | Yes |
| Input Validation | Not included | Included |
| equals() | Not included | Included |
| hashCode() | Not included | Included |
| Code Structure | Basic | More detailed |

### Comparison Result

The vague prompt generated a basic Student class because
the requirements were not clearly specified.

The specific prompt generated a more structured Student POJO
with validation and equality methods.

Therefore, specific prompts generally help AI generate code
that better matches the required functionality.

## 5. Conclusion

This task helped me understand how prompt quality affects
AI-generated Java code. I also learned the importance of
reviewing AI-generated code for correctness, security,
validation and maintainability.
