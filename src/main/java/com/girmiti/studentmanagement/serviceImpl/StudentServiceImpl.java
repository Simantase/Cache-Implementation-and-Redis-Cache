package com.girmiti.studentmanagement.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.girmiti.studentmanagement.entity.Student;
import com.girmiti.studentmanagement.exception.StudentNotFoundException;
import com.girmiti.studentmanagement.repository.StudentRepository;
import com.girmiti.studentmanagement.requestDto.StudentRequestDto;
import com.girmiti.studentmanagement.service.StudentService;
import com.girmiti.studentmanagement.utility.ResponseStructure;

@Component
public class StudentServiceImpl implements StudentService{


	private ResponseStructure<Student> responseStructure;
	private ResponseStructure<List<Student>> responseStructure2;
	private final String CACHE_NAME="students";


	@Autowired
	private StudentRepository studentRepository;



	public StudentServiceImpl(ResponseStructure<Student> responseStructure,
			ResponseStructure<List<Student>> responseStructure2) {
		super();
		this.responseStructure = responseStructure;
		this.responseStructure2 = responseStructure2;
	}
	@Override
	@Cacheable(cacheNames = "students", key = "#studentId")
	public Student fetchStudentById(int studentId) {

		return studentRepository.findById(studentId)
				.orElseThrow(() ->
				new StudentNotFoundException("No data is found with this id!!!"));
	}
	@Override
	@CachePut(cacheNames = "students", key = "#result.studentId")
	public Student save(StudentRequestDto studentRequestDto) {
		Student student = studentRepository.save(
				mapToStudent(studentRequestDto, new Student()));

		return student;
	}

	public Student mapToStudent(StudentRequestDto requestDto,Student student) {
		student.setStudentId(requestDto.getStudentId());
		student.setStudentName(requestDto.getStudentName());
		student.setStudentMarks(requestDto.getStudentMarks());
		return student;
	}




	@Override
	public ResponseEntity<ResponseStructure<List<Student>>> fetchAllStudents() {
		List<Student> students=studentRepository.findAll();
		if(!students.isEmpty()) {
			return ResponseEntity.ok(
					responseStructure2.setStatusCode(HttpStatus.OK.value())
					.setStatusMessage("All the data are fetched successfully")
					.setData(students));
		}
		else {
			throw new StudentNotFoundException("No Data Is Found");
		}
	}

	@Override
	@CachePut(cacheNames = CACHE_NAME,key = "#studentId")
	public ResponseEntity<ResponseStructure<Student>> updateStudent(int studentId, StudentRequestDto requestDto) {
		return studentRepository.findById(studentId).map(oldstudent->{
			oldstudent.setStudentName(requestDto.getStudentName());
			oldstudent.setStudentMarks(requestDto.getStudentMarks());
			Student updatedStudent=studentRepository.save(oldstudent);
			return ResponseEntity.ok(responseStructure.setStatusCode(HttpStatus.OK.value())
					.setStatusMessage("Data is updated successfully")
					.setData(updatedStudent));

		}).orElseThrow(()-> new StudentNotFoundException("Data Is Not Updated!!!"));
	}

	@Override
	@CacheEvict(cacheNames = CACHE_NAME,key="#studentId")
	public ResponseEntity<ResponseStructure<Student>> deleteStudentById(int studentId) {
		Optional<Student> optional=studentRepository.findById(studentId);
		return optional.map(student->{
			studentRepository.delete(student);
			return ResponseEntity.ok(responseStructure.setStatusCode(HttpStatus.OK.value())
					.setStatusMessage("Data is deleted successfully")
					.setData(student));
		}).orElseThrow(()-> new StudentNotFoundException("No data is found with this id!!!"));
	}


}
