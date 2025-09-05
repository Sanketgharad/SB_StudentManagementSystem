package in.sp.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.sp.main.entity.Student;

@Repository
public interface Studentrepository extends JpaRepository<Student, Integer> {

}
