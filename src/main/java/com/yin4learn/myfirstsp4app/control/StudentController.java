package com.yin4learn.myfirstsp4app.control;

import com.yin4learn.myfirstsp4app.model.Student;
import com.yin4learn.myfirstsp4app.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping("/allStudentRecord")
    public List<Student> getAllStudent() {
        List<Student> students = studentService.getAllStudent();
        return students;
    }

    @GetMapping("/allStudentRecordWithDao")
    public List<Student> getAllStudentWithDao() {
        List<Student> daoStudents = studentService.getAllStudentWithDao();
        return daoStudents;
    }

    @PostMapping("/addStudent")
    public void addStudent(@RequestBody Student student) {
        studentService.addStudent(student);
    }

    @GetMapping("/getStudentById/{id}")
    public Student getStudentById(@PathVariable int id) {
        return studentService.getStudentById(id);
    }

}
