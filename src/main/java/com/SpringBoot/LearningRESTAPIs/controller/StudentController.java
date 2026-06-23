package com.SpringBoot.LearningRESTAPIs.controller;

import com.SpringBoot.LearningRESTAPIs.dto.AddStudentRequestDto;
import com.SpringBoot.LearningRESTAPIs.dto.StudentDto;
import com.SpringBoot.LearningRESTAPIs.service.StudentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
@RequiredArgsConstructor
// Methods inside this class return JSON responses.
@RestController
//Url all student-related APIs.
@RequestMapping("/students")

public class StudentController {
    // Service layer dependency used to separate business logic
    // from controller logic.
    private final StudentService studentService;


   /* @GetMapping("/students")
    public List<StudentDto> getAllStudent(){
        return studentService.getAllStudents();
    }

   @GetMapping("/students/{id}/{name}")
    public String getStudentById(@PathVariable("id") Long studentId,@PathVariable String name){
        return " path variable "+studentId+" name is "+name;}*/

    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudent(){
      //  return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
        return ResponseEntity.ok(studentService.getAllStudents());
    }
    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id){
        return ResponseEntity.ok(studentService.getStudentById(id));
    }
    @PostMapping
    // @RequestBody converts JSON into Java object.

    public ResponseEntity<StudentDto> createNewStudent(@RequestBody @Valid AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id)
    {
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id,@RequestBody AddStudentRequestDto addStudentRequestDto)
    {
        return ResponseEntity.ok(studentService.updateStudent(id, addStudentRequestDto));
    }
    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> updatePartialStudent(@PathVariable Long id, @RequestBody Map<String, Object> updates)
    {
        return ResponseEntity.ok(studentService.updatePartialStudent(id, updates));
    }
    }
