package com.saroja.studentapp.service;

import com.saroja.studentapp.exception.StudentNotFoundException;
import com.saroja.studentapp.model.Student;
import com.saroja.studentapp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepo;

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    // Get student by ID — throws error if not found!
    public Student getStudentById(int id) {
        return studentRepo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    // Add new student
    public Student addStudent(Student student) {
        return studentRepo.save(student);
    }

    // Delete student
    public String deleteStudent(int id) {
        if (!studentRepo.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        studentRepo.deleteById(id);
        return "Student deleted successfully!";
    }
}