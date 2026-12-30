package com.example.student.notification;

import com.example.student.model.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Demonstration implementation. It records that an email would be sent,
 * without contacting an external mail server or logging the email address.
 */
@Service
public class LoggingStudentEmailSender implements StudentEmailSender {

    private static final Logger logger =
            LoggerFactory.getLogger(LoggingStudentEmailSender.class);

    @Override
    public void sendWelcomeEmail(Student student) {
        logger.info("Welcome email notification simulated for student id={}",
                student.getId());
    }
}
