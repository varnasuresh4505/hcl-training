package com.example.student.notification;

import com.example.student.model.Student;

/**
 * Abstraction for sending student email notifications.
 */
public interface StudentEmailSender {

    void sendWelcomeEmail(Student student);
}
