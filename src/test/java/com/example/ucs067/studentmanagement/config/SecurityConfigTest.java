package com.example.ucs067.studentmanagement.config;

import com.example.ucs067.studentmanagement.controller.HelloController;
import com.example.ucs067.studentmanagement.exception.GlobalExceptionHandler;
import com.example.ucs067.studentmanagement.repository.CourseRepository;
import com.example.ucs067.studentmanagement.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpHeaders;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(HelloController.class)
@Import({SecurityConfig.class, GlobalExceptionHandler.class})
@TestPropertySource(properties = {
        "spring.security.user.name=test-user",
        "spring.security.user.password=test-password"
})
class SecurityConfigTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentRepository studentRepository;

    @MockBean
    private CourseRepository courseRepository;

    @BeforeEach
    void setUp() {
        given(studentRepository.findAll()).willReturn(List.of());
    }

    @Test
    void helloIsPublic() throws Exception {
        mockMvc.perform(get("/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello, Spring Boot!"));
    }

    @Test
    void studentsRequiresAuthentication() throws Exception {
        mockMvc.perform(get("/students"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void studentsAcceptsValidCredentials() throws Exception {
        mockMvc.perform(get("/students")
                        .header(HttpHeaders.AUTHORIZATION,
                                basicAuthorization("test-user", "test-password")))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void studentsRejectsInvalidCredentials() throws Exception {
        mockMvc.perform(get("/students")
                        .header(HttpHeaders.AUTHORIZATION,
                                basicAuthorization("test-user", "wrong-password")))
                .andExpect(status().isUnauthorized());
    }

    private String basicAuthorization(String username, String password) {
        String credentials = username + ":" + password;
        String encodedCredentials = Base64.getEncoder().encodeToString(
                credentials.getBytes(StandardCharsets.UTF_8));
        return "Basic " + encodedCredentials;
    }
}
