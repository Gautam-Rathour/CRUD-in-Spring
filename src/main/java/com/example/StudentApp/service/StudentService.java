package com.example.StudentApp.service;

import com.example.StudentApp.model.Student;
import com.example.StudentApp.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {


    @Autowired
    private StudentRepo repo;

    public Student addStudent(Student student) {
        return repo.save(student);
    }

    public List<Student> getAllStudent() {
        return repo.findAll();
    }

    public Student getStudentById(int id) {
        return repo.findById(id).orElse(null);
    }

    public Student updateStudent(int id, Student newData) {
        Student student = repo.findById(id).orElse(null);

        if(student != null) {
            student.setName(newData.getName());
            student.setAge(newData.getAge());
            student.setCourse(newData.getCourse());

            return repo.save(student);
        }

        return null;
    }

    public String deleteStudent(int id) {
        repo.deleteById(id);
        return "Deleted Successfully";
    }
}
