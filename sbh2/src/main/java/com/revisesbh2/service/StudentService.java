package com.revisesbh2.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.revisesbh2.model.Student;
import com.revisesbh2.repository.StudentRepository;

@Service
public class StudentService {

	
		@Autowired
		StudentRepository studentRepository;
		
		public List<Student> getAllStudents(){
			List<Student>  students = new ArrayList<Student>();
			studentRepository.findAll().forEach(student->students.add(student));
			
			
			
			return students;
			
		}
			  public Student getStudentById(int id) {
				  
				  return studentRepository.findById(id).get();
				  
				  
			  }
			public void delete(int id) {
				// TODO Auto-generated method stub
				studentRepository.deleteById(id);
				
			}
			public void saveOrUpdate(Student student) {
				// TODO Auto-generated method stub
				studentRepository.save(student);
				
			}
			  
			   
		
		
		
		
		
		
		
		
		
}
