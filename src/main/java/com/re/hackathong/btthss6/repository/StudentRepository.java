package com.re.hackathong.btthss6.repository;

import com.re.hackathong.btthss6.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
}
