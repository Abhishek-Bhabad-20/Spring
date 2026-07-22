package com.example.student.controller;

import com.example.student.entity.Student;
import com.example.student.entity.StudentResponse;
import com.example.student.services.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "*")
public class StudentRestController {

    @Autowired
    StudentService studentService;

    // GET /students - Retrieve all students
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // GET /students/{id} - Retrieve student details by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.searchStudentOnBasisId(id);
    }

    // POST /students - Create a new student with validation
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student addStudent(@Valid @RequestBody Student student) {
        Student createdStudent = studentService.addStudent(student);
        createdStudent.setStatus("Student is added");
        return createdStudent;
    }

    // PUT /students/{id} - Update details of an existing student
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudent(@PathVariable Long id, @Valid @RequestBody Student studentDetails) {
        StudentResponse studentResponse = new StudentResponse();

        // Bind the ID from the path variable to the payload to ensure correctness
        studentDetails.setId(id);

        Student updatedStudent = studentService.updateStudent(studentDetails);
        if (updatedStudent != null) {
            studentResponse.setStatusCode(200);
            studentResponse.setStatusMsg("Student details are updated");
            studentResponse.setResponseDate(LocalDate.now());
            return ResponseEntity.status(HttpStatus.OK).body(studentResponse);
        } else {
            studentResponse.setStatusCode(404);
            studentResponse.setStatusMsg("Student not found");
            studentResponse.setResponseDate(LocalDate.now());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(studentResponse);
        }
    }

    // DELETE /students/{id} - Delete a student record by ID
    @DeleteMapping("/{id}")
    public Student deleteStudent(@PathVariable Long id) {
        return studentService.deleteStudentById(id);
    }
}
