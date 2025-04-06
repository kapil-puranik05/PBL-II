package com.pbl.sehrersterprototyp.controllers;

import com.pbl.sehrersterprototyp.services.UserDetailsImpl;
import org.springframework.security.core.Authentication;
import com.pbl.sehrersterprototyp.models.StudentObject;
import com.pbl.sehrersterprototyp.repositories.StudentRepository;
import com.pbl.sehrersterprototyp.requests.AttendanceUpdateRequest;
import com.pbl.sehrersterprototyp.requests.MarksUpdateRequest;
import com.pbl.sehrersterprototyp.services.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    private final StudentRepository studentRepository;

    public StudentController(StudentService studentService, StudentRepository studentRepository) {
        this.studentService = studentService;
        this.studentRepository = studentRepository;
    }

    @GetMapping("/me")
    public ResponseEntity<StudentObject> getStudentData(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = ((UserDetailsImpl) auth.getPrincipal()).getEmail();
        Optional<StudentObject> student = studentRepository.findByEmail(email);
        if(student.isPresent()){
            return ResponseEntity.ok(student.get());
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public List<StudentObject> getAllStudents() {
        return studentRepository.findAll();
    }

    //API Testing method
    @GetMapping("/ping")
    public String testPing(){
        return "pong";
    }

    @PostMapping
    public ResponseEntity<String> addStudent(@RequestBody StudentObject studentObject){
        System.out.println("RECEIVED FROM FRONTEND: " + studentObject.getName());
        String status = studentService.registerStudent(studentObject);
        return ResponseEntity.ok(status);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudent(@PathVariable Long id,@RequestBody StudentObject studentObject){
        String status = studentService.updateStudentData(id,studentObject);
        if(status.equals("Student data updated successfully")){
            return ResponseEntity.ok(status);
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{rollNo}/attendance")
    public ResponseEntity<String> updateStudentAttendance(
            @PathVariable String rollNo,
            @RequestBody AttendanceUpdateRequest request) {

        String status = studentService.updateStudentAttendance(
                rollNo, request.getSub1(), request.getSub2(), request.getSub3(), request.getTotal()
        );

        if(status.equals("Student attendance updated successfully")) {
            return ResponseEntity.ok(status);
        } else {
            return ResponseEntity.notFound().build();
        }
    }


    @PutMapping("/{rollNo}/marks")
    public ResponseEntity<String> updateStudentMarks(
            @PathVariable String rollNo,
            @RequestBody MarksUpdateRequest request){
        String status = studentService.updateStudentMarks(
                rollNo, request.getSub1(), request.getSub2(), request.getSub3(), request.getTotal()
        );
        if(status.equals("Student score updated successfully")){
            return ResponseEntity.ok(status);
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        String verdict = studentService.deleteStudent(id);
        if(verdict.equals("Student deleted successfully")){
            return ResponseEntity.ok(verdict);
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }
}