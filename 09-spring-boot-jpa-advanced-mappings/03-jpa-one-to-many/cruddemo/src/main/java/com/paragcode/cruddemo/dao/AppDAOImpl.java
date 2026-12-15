package com.paragcode.cruddemo.dao;

import com.paragcode.cruddemo.entity.Course;
import com.paragcode.cruddemo.entity.Instructor;
import com.paragcode.cruddemo.entity.InstructorDetail;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class AppDAOImpl implements AppDAO {

	// define field for entity manager
	private EntityManager entityManager;

	// inject entity manager using constructor injection
    @Autowired
	public AppDAOImpl(EntityManager entityManager) {
		this.entityManager = entityManager;
	}

	@Override
	@Transactional
	public void save(Instructor theInstructor) {
		entityManager.persist(theInstructor);
	}

	@Override
	public Instructor findInstructorById(int theId) {
		return entityManager.find(Instructor.class, theId);
	}

	@Override
	@Transactional
	public void deleteInstructorById(int theId) {
		// retrieve the instructor
		InstructorDetail tempInstructorDetail = entityManager.find(InstructorDetail.class, theId);

		// remove the associated object reference
		// break bidirectional link
		tempInstructorDetail.getInstructor().setInstructorDetail(null);

		// delete the instructor
		entityManager.remove(tempInstructorDetail);
	}

	@Transactional
	public void findInstructorWithCourses() {

		int theId = 2;
		System.out.println("Finding instructor id: " + theId);

		Instructor tempInstructor = this.findInstructorById(theId);
		System.out.println("tempInstructor: " + tempInstructor);
		System.out.println("the associated courses: " + tempInstructor.getCourses());

		System.out.println("Done!");
	}

	@Override
	public Instructor findInstructorByIdJoinFetch(int theId) {
		TypedQuery<Instructor> query = entityManager.createQuery(
				"select i FROM Instructor i " +
						"JOIN FETCH i.courses " +
						"JOIN FETCH i.instructorDetail " +
						"where i.id = :data",
				Instructor.class);
		query.setParameter("data", theId);
		// execute query
		return query.getSingleResult();
	}

	@Override
	@Transactional
	public void update(Instructor tempInstructor) {
		entityManager.merge(tempInstructor);
	}

	@Override
	@Transactional
	public void update(Course tempCourse) {
		entityManager.merge(tempCourse);
	}

	@Override
	public Course findCourseById(int theId) {
		return entityManager.find(Course.class, theId);
	}

	@Override
	public InstructorDetail findInstructorDetailById(int theId) {
		return entityManager.find(InstructorDetail.class, theId);
	}

	@Override
	public List<Course> findCoursesByInstructorId(int theId) {
		// create query
		TypedQuery<Course> query = entityManager.createQuery("from Course where instructor.id = :data", Course.class);
		query.setParameter("data", theId);

		// execute query
		List<Course> courses = query.getResultList();
		return courses;
	}

	@Override
	@Transactional
	public void deleteInstructorDetailById(int theId) {
		// retrieve instructor detail
		InstructorDetail tempInstructorDetail = entityManager.find(InstructorDetail.class, theId);

		// remove the associated object reference
		// break bi-directional link
		tempInstructorDetail.getInstructor().setInstructorDetail(null);

		// delete the instructor detail
		entityManager.remove(tempInstructorDetail);
	}


}
