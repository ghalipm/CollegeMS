package org.vc.college_ms;
import org.vc.college_ms.StudentController.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;

@WebMvcTest(StudentController.class)
public class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private StudentRepository studentRepository;

    @Test
    void getStudentList_returnsAllStudents() throws Exception {
        Student s1 = new Student();
        Student s2 = new Student();
        given(studentRepository.findAll()).willReturn(List.of(s1, s2));

        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void getStudentById_whenFound_returnsOk() throws Exception {
        Student student = new Student();
        given(studentRepository.findById(1L)).willReturn(Optional.of(student));

        mockMvc.perform(get("/api/students/{id}", 1))
                .andExpect(status().isOk());
    }

    @Test
    void getStudentById_whenMissing_returnsNotFound() throws Exception {
        given(studentRepository.findById(99L)).willReturn(Optional.empty());

        mockMvc.perform(get("/api/students/{id}", 99))
                .andExpect(status().isNotFound());
    }

    @Test
    void addStudent_savesAndReturnsStudent() throws Exception {
        Student input = new Student();
        Student saved = new Student();
        given(studentRepository.save(any(Student.class))).willReturn(saved);

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isOk());

        verify(studentRepository).save(any(Student.class));
    }

    @Test
    void deleteStudent_whenExists_returnsNoContent() throws Exception {
        given(studentRepository.existsById(1L)).willReturn(true);

        mockMvc.perform(delete("/api/students/{id}", 1))
                .andExpect(status().isNoContent());

        verify(studentRepository).deleteById(1L);
    }

    @Test
    void deleteStudent_whenMissing_returnsNotFound() throws Exception {
        given(studentRepository.existsById(99L)).willReturn(false);

        mockMvc.perform(delete("/api/students/{id}", 99))
                .andExpect(status().isNotFound());

        verify(studentRepository, never()).deleteById(99L);
    }
}