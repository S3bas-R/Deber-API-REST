package com.pucetec.students.controllers

import com.fasterxml.jackson.databind.ObjectMapper
import com.pucetec.students.dto.StudentRequest
import com.pucetec.students.dto.StudentResponse
import com.pucetec.students.services.StudentService
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.mockito.Mockito.*
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.mock.MockBean
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.result.MockMvcResultMatchers

@SpringBootTest
@AutoConfigureMockMvc
@DisplayName("StudentController Integration Tests")
class StudentControllerTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    @MockBean
    private lateinit var studentService: StudentService

    @BeforeEach
    fun setUp() {
        reset(studentService)
    }

    @Test
    @DisplayName("POST /api/students - Should create a student successfully")
    fun testCreateStudent() {
        // Arrange
        val request = StudentRequest(
            name = "Ana García",
            email = "ana@example.com"
        )
        val response = StudentResponse(
            id = 1L,
            name = "Ana García",
            email = "ana@example.com"
        )

        `when`(studentService.createStudent(any())).thenReturn(response)

        // Act & Assert
        mockMvc.perform(
            MockMvcRequestBuilders.post("/api/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        )
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(1))
            .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("Ana García"))
            .andExpect(MockMvcResultMatchers.jsonPath("$.email").value("ana@example.com"))

        verify(studentService, times(1)).createStudent(any())
    }

    @Test
    @DisplayName("GET /api/students - Should return all students")
    fun testGetAllStudents() {
        // Arrange
        val students = listOf(
            StudentResponse(id = 1L, name = "Juan", email = "juan@example.com"),
            StudentResponse(id = 2L, name = "María", email = "maria@example.com")
        )

        `when`(studentService.getAllStudents()).thenReturn(students)

        // Act & Assert
        mockMvc.perform(
            MockMvcRequestBuilders.get("/api/students")
                .contentType(MediaType.APPLICATION_JSON)
        )
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$[0].id").value(1))
            .andExpect(MockMvcResultMatchers.jsonPath("$[0].name").value("Juan"))
            .andExpect(MockMvcResultMatchers.jsonPath("$[1].id").value(2))
            .andExpect(MockMvcResultMatchers.jsonPath("$[1].name").value("María"))

        verify(studentService, times(1)).getAllStudents()
    }

    @Test
    @DisplayName("GET /api/students - Should return empty list")
    fun testGetAllStudentsEmpty() {
        // Arrange
        `when`(studentService.getAllStudents()).thenReturn(emptyList())

        // Act & Assert
        mockMvc.perform(
            MockMvcRequestBuilders.get("/api/students")
                .contentType(MediaType.APPLICATION_JSON)
        )
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$").isArray)
            .andExpect(MockMvcResultMatchers.jsonPath("$.length()").value(0))

        verify(studentService, times(1)).getAllStudents()
    }

    @Test
    @DisplayName("POST /api/students - Should create student without email")
    fun testCreateStudentWithoutEmail() {
        // Arrange
        val request = StudentRequest(
            name = "Roberto",
            email = null
        )
        val response = StudentResponse(
            id = 5L,
            name = "Roberto",
            email = null
        )

        `when`(studentService.createStudent(any())).thenReturn(response)

        // Act & Assert
        mockMvc.perform(
            MockMvcRequestBuilders.post("/api/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        )
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(5))
            .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("Roberto"))
            .andExpect(MockMvcResultMatchers.jsonPath("$.email").isEmpty)

        verify(studentService, times(1)).createStudent(any())
    }
}
