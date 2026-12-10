package org.vc.college_ms;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void saveAndFindById_persistsAndRetrievesStudent() {
        Student student = new Student();
        // Set required fields if needed, e.g.:
        // student.setName("Alice");

        Student saved = studentRepository.save(student);
        Optional<Student> found = studentRepository.findById(saved.getId());

        assertThat(found).isPresent();
        assertThat(found.get().getId()).isEqualTo(saved.getId());
    }

    @Test
    void findAll_returnsSavedStudents() {
        studentRepository.save(new Student());
        studentRepository.save(new Student());

        List<Student> students = studentRepository.findAll();

        assertThat(students).hasSize(2);
    }

    @Test
    void deleteById_removesStudent() {
        Student saved = studentRepository.save(new Student());
        int id = Math.toIntExact(saved.getId());

        studentRepository.deleteById((long) id);

        assertThat(studentRepository.existsById((long) id)).isFalse();
    }
}