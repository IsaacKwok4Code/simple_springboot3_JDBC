package com.yin4learn.myfirstsp4app.repo;

import com.yin4learn.myfirstsp4app.model.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

}
