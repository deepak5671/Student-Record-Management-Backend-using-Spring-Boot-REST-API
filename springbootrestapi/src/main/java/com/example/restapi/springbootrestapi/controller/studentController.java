package com.example.restapi.springbootrestapi.controller;

import java.util.List;
import com.example.restapi.springbootrestapi.entity.student;
import com.example.restapi.springbootrestapi.repository.studentRepository;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class studentController {
	@Autowired
studentRepository repo;
	@GetMapping("/student") 
	
	public List<student> getAllStudent()
	{
		List<student> stud=repo.findAll();
		return stud;
	}
	
	@GetMapping("/student/{id}") 
	
	public student getStudent(@PathVariable int id)
	{
		student stud=repo.findById(id).get();
		return stud;
	}
	
	@PostMapping("/student/add")
	@ResponseStatus(code = HttpStatus.CREATED)
	public void createStudent(@RequestBody student stud)
	{
		repo.save(stud);
	}
	@PutMapping("/student/update/{id}")
	public student updateStudent(@PathVariable int id)
	{
	student stud=repo.findById(id).get();
	stud.setName("ravi");
	stud.setPercentage(75);
	repo.save(stud);
	return stud;
	
	}
@DeleteMapping("/student/delete/{id}")
public void removeStudent(@PathVariable int id){
	student stud=repo.findById(id).get();
	
	repo.delete(stud);
	
}
}
