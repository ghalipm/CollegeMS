package org.vc.college_ms;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {
    private final StudentRepository studentRepository;
    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // GET: Retrieve all students from SQL Server
    @GetMapping("/students")
    public List<Student> getStudentList() {
        return studentRepository.findAll();
    }

    // GET: Retrieve a student by ID
    @GetMapping("/students/{id}")
    public ResponseEntity<Student> getStudentById(
            @PathVariable int id) {

        return studentRepository.findById((long) id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Insert a new student into SQL Server
    @PostMapping("/students")
    public Student addStudent(
            @RequestBody Student newStudent) {

        return studentRepository.save(newStudent);
    }

    // DELETE: Delete a student from SQL Server
    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable int id) {

        if (!studentRepository.existsById((long) id)) {
            return ResponseEntity.notFound().build();
        }

        studentRepository.deleteById((long) id);

        return ResponseEntity.noContent().build();
    }
}
