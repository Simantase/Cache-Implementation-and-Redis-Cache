package com.girmiti.studentmanagement.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.girmiti.studentmanagement.entity.Student;
import com.girmiti.studentmanagement.requestDto.StudentRequestDto;
import com.girmiti.studentmanagement.utility.ResponseStructure;

@Service
public interface StudentService {

	public Student save(StudentRequestDto studentRequestDto);

	public Student fetchStudentById(int studentId);

	public ResponseEntity<ResponseStructure<List<Student>>> fetchAllStudents();

	public ResponseEntity<ResponseStructure<Student>> updateStudent(int studentId, StudentRequestDto requestDto);

	public ResponseEntity<ResponseStructure<Student>> deleteStudentById(int studentId);

}
