package com.SpringBoot.LearningRESTAPIs.service;

import com.SpringBoot.LearningRESTAPIs.dto.AddStudentRequestDto;
import com.SpringBoot.LearningRESTAPIs.dto.StudentDto;

import java.util.List;
import java.util.Map;
// Interface contains method declarations only.
// Actual implementation is provided in StudentServiceImpl class.
public interface StudentService {
    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(Long id);

    StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}
