package com.girmiti.studentmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.girmiti.studentmanagement.entity.Student;
import com.girmiti.studentmanagement.requestDto.StudentRequestDto;
import com.girmiti.studentmanagement.service.StudentService;
import com.girmiti.studentmanagement.utility.ResponseStructure;

@RestController
@RequestMapping("/student")
public class StudentController {

	@Autowired
	private StudentService studentService;

	@PostMapping("/saveStudent")
	public ResponseEntity<ResponseStructure<Student>> save(@RequestBody StudentRequestDto dto) {

		Student student = studentService.save(dto);

		return ResponseEntity.ok(
				new ResponseStructure<Student>()
				.setStatusCode(HttpStatus.OK.value())
				.setStatusMessage("Data Is Saved Successfully")
				.setData(student)
				);
	}
	@GetMapping("/fetchStudentById")
	public ResponseEntity<ResponseStructure<Student>> fetchStudentById(@RequestParam int studentId) {

		Student student = studentService.fetchStudentById(studentId);

		return ResponseEntity.ok(
				new ResponseStructure<Student>()
				.setStatusCode(HttpStatus.OK.value())
				.setStatusMessage("Data Is Fetched Successfully")
				.setData(student)
				);
	}
	@GetMapping("/fetchAllStudents")
	public ResponseEntity<ResponseStructure<List<Student>>> fetchAllStudents(){
		return studentService.fetchAllStudents();
	}
	@PutMapping("/updateStudent")
	public ResponseEntity<ResponseStructure<Student>> updateStudent(@RequestParam int studentId,@RequestBody StudentRequestDto requestDto){
		return studentService.updateStudent(studentId,requestDto);
	}
	@DeleteMapping("/deleteStudentById")
	public ResponseEntity<ResponseStructure<Student>> deleteStudentById(@RequestParam int studentId){
		return studentService.deleteStudentById(studentId);
	}
}
