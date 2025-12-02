package com.yin4learn.myfirstsp4app.service;

import com.yin4learn.myfirstsp4app.dao.StudentDao;
import com.yin4learn.myfirstsp4app.model.Student;
import com.yin4learn.myfirstsp4app.repo.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private static final Logger log = LoggerFactory.getLogger(StudentService.class);
    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Autowired
    public StudentDao studentDao;

    public List<Student> getAllStudent() {
        return studentRepository.findAll();
    }

    public List<Student> getAllStudentWithDao() {
        return studentDao.getAllStudent();
    }

    public void addStudent(Student student) {
        studentDao.addStudent(student);
        // studentRepository.save(student);
        log.info("insert successful");
    }

    public Student getStudentById(int id) {
        return studentDao.getStudentById(id);
    }
}
