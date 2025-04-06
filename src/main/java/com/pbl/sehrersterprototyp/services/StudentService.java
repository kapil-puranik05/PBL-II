package com.pbl.sehrersterprototyp.services;

import com.pbl.sehrersterprototyp.models.StudentObject;
import com.pbl.sehrersterprototyp.repositories.StudentRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    private QueryFilterService queryFilterService;

    @Autowired
    private SQLQueryCheck sqlQueryCheck;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    @Transactional
    public StudentObject getStudentData(String email){
        Optional<StudentObject> studentObject = studentRepository.findByEmail(email);
        if(studentObject.isPresent()){
            System.out.println("Student found");
            return studentObject.get();
        }
        else{
            throw new EntityNotFoundException("Student not found");
        }
    }

    @Transactional
    public String registerStudent(StudentObject studentObject){
        List<String> inputs = List.of(
                studentObject.getName(),
                studentObject.getBranch(),
                studentObject.getYear(),
                studentObject.getRollNo(),
                studentObject.getEmail()
        );
        for (String input : inputs) {
            if (queryFilterService.queryCheck(input) == 1 && sqlQueryCheck.isQuery(input)) {
                return "Blocked: Harmful Query Detected";
            }
        }
        if(studentRepository.findByRollNo(studentObject.getRollNo()).isPresent()){
            return "Roll number already exists";
        }
        if(studentRepository.findByEmail(studentObject.getEmail()).isPresent()){
            return "Email already exists";
        }
        studentRepository.save(studentObject);
        System.out.println("The student has been added to the database");
        return "Student registered successfully";
    }

    @Transactional
    public String updateStudentData(Long id,StudentObject studentObject){
        List<String> inputs = List.of(
                studentObject.getName(),
                studentObject.getBranch(),
                studentObject.getYear(),
                studentObject.getRollNo(),
                studentObject.getEmail()

        );
        for (String input : inputs) {
            if (queryFilterService.queryCheck(input) == 1 && sqlQueryCheck.isQuery(input)) {
                return "Blocked: Harmful Query Detected";
            }
        }
        Optional<StudentObject> existingStudent = studentRepository.findById(id);
        if(existingStudent.isPresent()){
            StudentObject currentStudent = existingStudent.get();
            currentStudent.setName(studentObject.getName());
            currentStudent.setBranch(studentObject.getBranch());
            currentStudent.setYear(studentObject.getYear());
            currentStudent.setRollNo(studentObject.getRollNo());
            currentStudent.setEmail(studentObject.getEmail());
            System.out.println("Student data has been updated");
            studentRepository.save(currentStudent);
            return "Student data updated successfully";
        }
        else{
            return "Student is not found";
        }
    }

    @Transactional
    public String updateStudentAttendance(String rollNo,double sub1,double sub2,double sub3,double attendance){
        Optional<StudentObject> existingStudent = studentRepository.findByRollNo(rollNo);
        if(existingStudent.isPresent()){
            StudentObject currentStudent = existingStudent.get();
            currentStudent.setSubjectAttendance1(sub1);
            currentStudent.setSubjectAttendance2(sub2);
            currentStudent.setSubjectAttendance3(sub3);
            attendance = (sub1 + sub2 + sub3) / 3;
            currentStudent.setAttendance(attendance);
            System.out.println("Student attendance has been updated");
            studentRepository.save(currentStudent);
            return "Student attendance updated successfully";
        }
        else{
            return "Student not found";
        }
    }

    @Transactional
    public String updateStudentMarks(String rollNo,double sub1,double sub2,double sub3,double marks){
        Optional<StudentObject> existingStudent = studentRepository.findByRollNo(rollNo);
        if(existingStudent.isPresent()){
            StudentObject currentStudent = existingStudent.get();
            currentStudent.setSubjectMarks1(sub1);
            currentStudent.setSubjectMarks2(sub2);
            currentStudent.setSubjectMarks3(sub3);
            marks = (sub1 + sub2 + sub3) / 3;
            currentStudent.setMarks(marks);
            System.out.println("Student score has been updated");
            studentRepository.save(currentStudent);
            return "Student score updated successfully";
        }
        else{
            return "Student not found";
        }
    }

    @Transactional
    public String deleteStudent(Long id){
        if(studentRepository.existsById(id)){
            studentRepository.deleteById(id);
            return "Student deleted successfully";
        }
        else{
            return "Student doesn't exist";
        }
    }

    @Transactional
    public String deleteStudentByRollNo(String rollNo) {
        if (studentRepository.findByRollNo(rollNo).isPresent()) {
            StudentObject existingStudent = studentRepository.findByRollNo(rollNo).get();
            studentRepository.delete(existingStudent);
            return "Student deleted successfully";
        } else {
            return "Student doesn't exist";
        }
    }

}