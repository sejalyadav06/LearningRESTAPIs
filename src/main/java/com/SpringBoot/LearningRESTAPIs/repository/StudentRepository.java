package com.SpringBoot.LearningRESTAPIs.repository;

import com.SpringBoot.LearningRESTAPIs.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
// Indicates that this interface belongs to the Repository layer
@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
}
