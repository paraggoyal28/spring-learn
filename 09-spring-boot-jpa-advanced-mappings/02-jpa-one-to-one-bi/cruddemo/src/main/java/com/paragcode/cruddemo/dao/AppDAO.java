package com.paragcode.cruddemo.dao;

import com.paragcode.cruddemo.entity.Instructor;
import com.paragcode.cruddemo.entity.InstructorDetail;

public interface AppDAO {
	void save(Instructor theInstructor);
	Instructor findInstructorById(int theId);
	void deleteInstructorById(int theId);
	InstructorDetail findInstructorDetailById(int theId);
	void deleteInstructorDetailById(int theId);
}
