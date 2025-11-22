package com.institute.service;

import com.institute.entity.Student;
import com.institute.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    
    @Autowired
    private StudentRepository studentRepository;
    
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    
    public List<Student> getActiveStudents() {
        return studentRepository.findByIsActiveTrue();
    }
    
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }
    
    public Optional<Student> getStudentByEmail(String email) {
        return studentRepository.findByEmail(email);
    }
    
    public Student registerStudent(Student student) {
        student.setCreatedAt(LocalDateTime.now());
        student.setIsActive(true);
        return studentRepository.save(student);
    }
    
    public Optional<Student> login(String email, String password) {
        Optional<Student> student = studentRepository.findByEmailAndPassword(email, password);
        if (student.isPresent() && student.get().getIsActive()) {
            Student s = student.get();
            s.setLastLogin(LocalDateTime.now());
            studentRepository.save(s);
            return Optional.of(s);
        }
        return Optional.empty();
    }
    
    public void logout(Long studentId) {
        // Additional logout logic can be added here
        System.out.println("Student " + studentId + " logged out");
    }
    
    public Student updateStudentProfile(Long studentId, Student studentDetails) {
        return studentRepository.findById(studentId).map(student -> {
            if (studentDetails.getName() != null) student.setName(studentDetails.getName());
            if (studentDetails.getPhone() != null) student.setPhone(studentDetails.getPhone());
            if (studentDetails.getDateOfBirth() != null) student.setDateOfBirth(studentDetails.getDateOfBirth());
            if (studentDetails.getProfilePicture() != null) student.setProfilePicture(studentDetails.getProfilePicture());
            return studentRepository.save(student);
        }).orElse(null);
    }
    
    public Long getActiveStudentCount() {
        return studentRepository.countActiveStudents();
    }
}