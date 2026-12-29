package com.example.student.controller;

import com.example.student.model.Student;
import com.example.student.service.StudentService;
import com.example.student.config.CorrelationIdFilter;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.context.annotation.Import;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(StudentController.class)
@Import(CorrelationIdFilter.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StudentService studentService;

    @Test
    void shouldReturnStudentById() throws Exception {

        Student student = new Student(
                "Varna",
                "varna@gmail.com",
                85
        );

        student.setId(1L);

        when(studentService.getStudentById(1L))
                .thenReturn(student);

        mockMvc.perform(get("/api/students/1").header("X-Correlation-ID", "test-request-123"))
                .andExpect(status().isOk())
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.header()
                        .string("X-Correlation-ID", "test-request-123"))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Varna"))
                .andExpect(jsonPath("$.email").value("varna@gmail.com"))
                .andExpect(jsonPath("$.marks").value(85));

        verify(studentService).getStudentById(1L);
    }
}
