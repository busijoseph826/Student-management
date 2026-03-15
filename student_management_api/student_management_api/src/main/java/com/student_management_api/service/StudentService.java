package com.student_management_api.service;

import com.student_management_api.model.Student;
import com.student_management_api.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student student){
        return studentRepository.save(student);
    }
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }
    public Student getStudentById(Long id){
        return studentRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Student not found"));
    }
    public void deleteStudent(Long id){
        if(!studentRepository.existsById(id)){
            throw new RuntimeException("Student not found");
        }
        studentRepository.deleteById(id);
    }
    public Student updateStudent(Long id,Student student){
        Student exstingStudent = getStudentById(id);

        exstingStudent.setName(student.getName());
        exstingStudent.setEmail(student.getEmail());
        exstingStudent.setCourse(student.getCourse());
        exstingStudent.setEnrollmentDate(student.getEnrollmentDate());

        return studentRepository.save(exstingStudent);
    }
}
