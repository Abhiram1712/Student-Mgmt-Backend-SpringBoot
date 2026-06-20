package com.example.mgmt;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

@Service
public class StudentService {

	@Autowired
	private StudentRepository studentRepository;

	public StudentService(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}
	
	public Student saveStudent(Student student) {
		return studentRepository.save(student);
	}
	
	public List<Student> findAll(){
		return studentRepository.findAll();
	}
	
	public Optional<Student> find(@PathVariable int id){
		return studentRepository.findById(id);
	}
	
	public void delete(@PathVariable int id) {
		studentRepository.deleteById(id);
	}
	
	public Optional<Object> update(@PathVariable int id,Student student) {
		return studentRepository.findById(id)
				.map(existingStudent -> {
					
					existingStudent.setName(student.getName());
					existingStudent.setBranch(student.getBranch());
					existingStudent.setRollno(student.getRollno());
					existingStudent.setCgpa(student.getCgpa());
					return studentRepository.save(existingStudent);
				});
		
	}
	
}
