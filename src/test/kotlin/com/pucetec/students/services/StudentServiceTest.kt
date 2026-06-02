package com.pucetec.students.services

import com.pucetec.students.dto.StudentRequest
import com.pucetec.students.entities.Student
import com.pucetec.students.repositories.StudentRepository
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.mockito.Mockito.*
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
@DisplayName("StudentService Tests")
class StudentServiceTest {

    private lateinit var studentService: StudentService
    private lateinit var studentRepository: StudentRepository

    @BeforeEach
    fun setUp() {
        studentRepository = mock(StudentRepository::class.java)
        studentService = StudentService(studentRepository)
    }

    @Test
    @DisplayName("Should create a student successfully")
    fun testCreateStudent() {
        // Arrange
        val request = StudentRequest(
            name = "Juan Pérez",
            email = "juan@example.com"
        )
        val savedStudent = Student(
            id = 1L,
            name = "Juan Pérez",
            email = "juan@example.com"
        )
        
        `when`(studentRepository.save(any())).thenReturn(savedStudent)

        // Act
        val response = studentService.createStudent(request)

        // Assert
        assertEquals(1L, response.id)
        assertEquals("Juan Pérez", response.name)
        assertEquals("juan@example.com", response.email)
        verify(studentRepository, times(1)).save(any())
    }

    @Test
    @DisplayName("Should get all students successfully")
    fun testGetAllStudents() {
        // Arrange
        val students = listOf(
            Student(id = 1L, name = "Juan", email = "juan@example.com"),
            Student(id = 2L, name = "María", email = "maria@example.com"),
            Student(id = 3L, name = "Carlos", email = "carlos@example.com")
        )
        
        `when`(studentRepository.findAll()).thenReturn(students)

        // Act
        val responses = studentService.getAllStudents()

        // Assert
        assertEquals(3, responses.size)
        assertEquals("Juan", responses[0].name)
        assertEquals("María", responses[1].name)
        assertEquals("Carlos", responses[2].name)
        verify(studentRepository, times(1)).findAll()
    }

    @Test
    @DisplayName("Should return empty list when no students exist")
    fun testGetAllStudentsEmpty() {
        // Arrange
        `when`(studentRepository.findAll()).thenReturn(emptyList())

        // Act
        val responses = studentService.getAllStudents()

        // Assert
        assertEquals(0, responses.size)
        verify(studentRepository, times(1)).findAll()
    }

    @Test
    @DisplayName("Should create student without email")
    fun testCreateStudentWithoutEmail() {
        // Arrange
        val request = StudentRequest(
            name = "Pedro López",
            email = null
        )
        val savedStudent = Student(
            id = 1L,
            name = "Pedro López",
            email = null
        )
        
        `when`(studentRepository.save(any())).thenReturn(savedStudent)

        // Act
        val response = studentService.createStudent(request)

        // Assert
        assertEquals(1L, response.id)
        assertEquals("Pedro López", response.name)
        assertEquals(null, response.email)
        verify(studentRepository, times(1)).save(any())
    }
}
