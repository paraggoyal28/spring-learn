package com.paragcode.cruddemo.dao;

import com.paragcode.cruddemo.entity.Course;
import com.paragcode.cruddemo.entity.Instructor;
import com.paragcode.cruddemo.entity.InstructorDetail;
import com.paragcode.cruddemo.entity.Student;

import java.util.List;

public interface AppDAO {
	void save(Instructor theInstructor);

	Instructor findInstructorById(int theId);

	void deleteInstructorById(int theId);

	InstructorDetail findInstructorDetailById(int theId);

	List<Course> findCoursesByInstructorId(int theId);

	void deleteInstructorDetailById(int theId);

	void findInstructorWithCourses();

	Instructor findInstructorByIdJoinFetch(int theId);

	void update(Instructor tempInstructor);

	void update(Course tempCourse);

	Course findCourseById(int theId);

    void deleteCourseById(int theId);

	void save(Course theCourse);

	Course findCourseAndReviewsByCourseId(int theId);

	Course findCourseAndStudentsByCourseId(int theId);

	Student findStudentAndCoursesByStudentId(int theId);

	void update(Student tempStudent);

	void deleteStudentById(int theId);
}
