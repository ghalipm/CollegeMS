package org.vc.college_ms;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer>{
}
// JpaRepository provides all the methods needed!