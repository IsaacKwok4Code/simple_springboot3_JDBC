package com.yin4learn.myfirstsp4app.control;

import com.yin4learn.myfirstsp4app.model.entity.Student;
import com.yin4learn.myfirstsp4app.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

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

}
