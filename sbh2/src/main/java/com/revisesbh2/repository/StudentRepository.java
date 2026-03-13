package com.revisesbh2.repository;

import org.springframework.data.repository.CrudRepository;

import com.revisesbh2.model.Student;

public interface StudentRepository extends CrudRepository<Student, Integer> {

}
