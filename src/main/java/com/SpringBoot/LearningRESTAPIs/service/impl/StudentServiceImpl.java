package com.SpringBoot.LearningRESTAPIs.service.impl;

import com.SpringBoot.LearningRESTAPIs.dto.AddStudentRequestDto;
import com.SpringBoot.LearningRESTAPIs.dto.StudentDto;
import com.SpringBoot.LearningRESTAPIs.entity.Student;
import com.SpringBoot.LearningRESTAPIs.repository.StudentRepository;
import com.SpringBoot.LearningRESTAPIs.service.StudentService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
// Marks this class as a Service layer bean managed by Spring
@RequiredArgsConstructor
@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents(){
        List<Student> students = studentRepository.findAll();
        // Convert each Student entity into StudentDto

        return students.
                stream().
                map(student -> new StudentDto(student.getId(),student.getName(),student.getEmail()))
                .toList();
    }

    @Override
    public StudentDto getStudentById(Long id) {

        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with ID:"+id));
        // Convert entity to DTO before sending response

        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {

        Student newStudent = modelMapper.map(addStudentRequestDto, Student.class);
        // Save student in database
        Student student = studentRepository.save(newStudent);
        // Convert saved entity into DTO

        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student does not exists by id:" +id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto) {
        Student student = studentRepository.findById(id).
                orElseThrow(() -> new IllegalArgumentException("Student not found with ID:"+id));
        // Copy new values from DTO to existing object
        modelMapper.map(addStudentRequestDto, student);

        student = studentRepository.save(student);
        return modelMapper.map(student, StudentDto.class);

    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id).
                orElseThrow(() -> new IllegalArgumentException("Student not found with ID:"+id));
        updates.forEach((field, value) ->{
            switch (field){
                case "name": student.setName((String) value);
                break;
                case "email": student.setEmail((String) value);
                break;
                default:
                    throw new IllegalArgumentException("field is not supported ");
            }
        });
        // Save updated student details
        Student savedStudent = studentRepository.save(student);
        // Convert entity to DTO and return response
        return modelMapper.map(student, StudentDto.class);
    }
}
