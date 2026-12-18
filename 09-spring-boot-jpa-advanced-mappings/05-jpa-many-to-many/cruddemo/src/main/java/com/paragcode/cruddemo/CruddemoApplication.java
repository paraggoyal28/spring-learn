package com.paragcode.cruddemo;

import com.paragcode.cruddemo.dao.AppDAO;
import com.paragcode.cruddemo.entity.Course;
import com.paragcode.cruddemo.entity.Instructor;
import com.paragcode.cruddemo.entity.InstructorDetail;
import com.paragcode.cruddemo.entity.Review;
import com.paragcode.cruddemo.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

  public static void main(String[] args) {
    SpringApplication.run(CruddemoApplication.class, args);
  }

  @Bean
  public CommandLineRunner commandLineRunner(AppDAO appDAO) {
    return runner -> {
   //   createCourseAndStudents(appDAO);

     //   findCourseAndStudents(appDAO);

    //    findStudentAndCourses(appDAO);

    //  addMoreCoursesToStudent(appDAO);

     // deleteCourse(appDAO);

      deleteStudent(appDAO);
    };
  }

	private void deleteStudent(AppDAO appDAO) {
		int theId = 1;

        System.out.println("Deleting student id: " + theId);

        appDAO.deleteStudentById(theId);

        System.out.println("Done!");
	}

	private void addMoreCoursesToStudent(AppDAO appDAO) {
		int theId = 2;
        Student tempStudent = appDAO.findStudentAndCoursesByStudentId(theId);

        // create more courses to the student
        Course tempCourse1 = new Course("Rubik's Cube - How to speed cube");
        Course tempCourse2 = new Course("Atari 2600 Game Development");

        // add the courses to the student
        tempStudent.addCourse(tempCourse1);
        tempStudent.addCourse(tempCourse2);

        System.out.println("Updating student: " + tempStudent);
        System.out.println("associated courses: " + tempStudent.getCourses());

        appDAO.update(tempStudent);

        System.out.println("Done!");
	}

	private void findStudentAndCourses(AppDAO appDAO) {
    int theId = 1;

    Student tempStudent = appDAO.findStudentAndCoursesByStudentId(theId);

    System.out.println("Student: " + tempStudent);

    System.out.println("Associated Courses: " + tempStudent.getCourses());

    System.out.println("Done!");
  }

	private void findCourseAndStudents(AppDAO appDAO) {

      int theId = 10;

      Course tempCourse = appDAO.findCourseAndStudentsByCourseId(theId);

      System.out.println("Course: "  + tempCourse);

      System.out.println("Associated Students: " + tempCourse.getStudents());

      System.out.println("Done!");
	}

	private void createCourseAndStudents(AppDAO appDAO) {

      // create a course
      Course tempCourse = new Course("Pacman = How to score 1 Million points");

      // create the students
      Student tempStudent1 = new Student("John", "Doe", "john.doe@gmail.com");
      Student tempStudent2 = new Student("Mary", "Public", "mary.public@gmail.com");

      // add students to the course
      tempCourse.addStudent(tempStudent1);
      tempCourse.addStudent(tempStudent2);

      // save the course and associated students
  	  System.out.println("Saving the course: " + tempCourse);
      System.out.println("Associated students: " + tempCourse.getStudents());

      appDAO.save(tempCourse);

      System.out.println("Done!");
    }

	private void deleteCourseAndReviews(AppDAO appDAO) {
		int theId = 10;

		System.out.println("Deleting course id: " + theId);

		// delete course and associated reviews
		appDAO.deleteCourseById(theId);

		System.out.println("Done!");
	}

	private void retrieveCourseAndReviews(AppDAO appDAO) {

	  // get the course and reviews
	  int theId = 10;
	  // the query fetch course and reviews by JOIN FETCH
	  Course tempCourse = appDAO.findCourseAndReviewsByCourseId(theId);

      // print the course
	  System.out.println(tempCourse);

	  // print the reviews
	  System.out.println(tempCourse.getReviews());

	  System.out.println("Done!");
	}

	private void createCourseAndReviews(AppDAO appDAO) {

    // create a course
    Course tempCourse = new Course("Pacman - How to score one million points");

    // add some reviews
    tempCourse.addReview(new Review("Great Course - Loved it"));
    tempCourse.addReview(new Review("Cool course.. job well done"));
    tempCourse.addReview(new Review("What a dumb course"));

    // save the course.. and leverage the cascade all
    System.out.println("Saving the course");
	System.out.println(tempCourse);
	System.out.println(tempCourse.getReviews());

	appDAO.save(tempCourse);

	System.out.println("Done!");
  }

  private void deleteCourse(AppDAO appDAO) {
    int theId = 10;

    System.out.println("Deleting course id: " + theId);

    appDAO.deleteCourseById(theId);

    System.out.println("Done!");
  }

  private void updateCourse(AppDAO appDAO) {
    int theId = 10;

    // find the course
    System.out.println("Finding course id: " + theId);
    Course tempCourse = appDAO.findCourseById(theId);

    // update the course
    System.out.println("Update the course: " + theId);
    tempCourse.setTitle("Work out of your comfort zone");
    appDAO.update(tempCourse);
    System.out.println("Done!");
  }

  private void updateInstructor(AppDAO appDAO) {
    int theId = 2;
    // find the instructor
    System.out.println("Finding instructor by id: " + theId);
    Instructor tempInstructor = appDAO.findInstructorById(theId);
    // update the data for the instructor
    System.out.println("Updating instructor id: " + theId);
    tempInstructor.setLastName("TESTER");
    appDAO.update(tempInstructor);
    System.out.println("Done");
  }

  private void findInstructorWithCoursesJoinFetch(AppDAO appDAO) {
    int theId = 2;

    // find the instructor

    System.out.println("Finding instructor id: " + theId);
    Instructor instructor = appDAO.findInstructorByIdJoinFetch(theId);
    System.out.println("tempInstructor: " + instructor);
    System.out.println("Associated courses: " + instructor.getCourses());
    System.out.println("Done!");
  }

  private void findInstructorWithCourses(AppDAO appDAO) {
    appDAO.findInstructorWithCourses();
  }

  private void findCoursesForInstructor(AppDAO appDAO) {
    int theId = 2;

    System.out.println("Finding instructor id: " + theId);
    Instructor tempInstructor = appDAO.findInstructorById(theId);
    System.out.println("tempInstructor: " + tempInstructor);

    // find courses for instructor
    System.out.println("Finding courses by instructor id: " + theId);
    List<Course> courses = appDAO.findCoursesByInstructorId(theId);
    tempInstructor.setCourses(courses);
    System.out.println("The associated course is: " + tempInstructor.getCourses());
    System.out.println("Done!");
  }



  private void createInstructorWithCourses(AppDAO appDAO) {
    // create the instructor
    Instructor tempInstructor =
      new Instructor("Susan", "Public", "susan.public@luv2code.com");

    // create the instructor detail
    InstructorDetail tempInstructorDetail =
      new InstructorDetail("http://www.youtube.com",
      "Video Games");

    // associate these objects together
    tempInstructor.setInstructorDetail(tempInstructorDetail);

    // create some courses
    Course tempCourse1 = new Course("Air Guitar - The Ultimate Guide");
    Course tempCourse2 = new Course("The Pinball masterclass");

    // add course to the instructor
    tempInstructor.add(tempCourse1);
    tempInstructor.add(tempCourse2);

    // Save the instructor
    //
    // NOTE: this will also save the courses
    // Because of CASCADETYPE.PERSIST
    //
    System.out.println("Saving instructor. " + tempInstructor);
    System.out.println("The courses: " + tempInstructor.getCourses());
    appDAO.save(tempInstructor);

    System.out.println("Done!");
  }

  private void deleteInstructorDetail(AppDAO appDAO) {
    int theId = 3;
    System.out.println("Deleting instructor detail is: " + theId);
    appDAO.deleteInstructorById(theId);
    System.out.println("Done!");
  }

  private void findInstructorDetail(AppDAO appDAO) {
    // get the instructor detail
    int theId = 2;
    InstructorDetail tempInstructorDetail = appDAO.findInstructorDetailById(theId);

    // print the instructor detail
    System.out.println("Instructor detail: " + tempInstructorDetail);

    // print the associated instructor
    System.out.println("associated instructor detail: " + tempInstructorDetail.getInstructor());

    System.out.println("Done!");
  }

  private void deleteInstructor(AppDAO appDAO) {
    int theId = 2;

    System.out.println("Deleting instance Id: " + theId);

    appDAO.deleteInstructorById(theId);

    System.out.println("Done!!");
  }

  private void findInstructor(AppDAO appDAO) {
    int theId = 2;
    System.out.println("Finding instructor with id: "+ theId);
    Instructor tempInstructor = appDAO.findInstructorById(theId);
    System.out.println("tempInstructor: " + tempInstructor);
    System.out.println("the associated instructor details: " + tempInstructor.getInstructorDetail());
  }

  private void createInstructor(AppDAO appDAO) {
    // create the instructor
    /*
    Instructor tempInstructor = new Instructor("Chad", "Darby", "darby@luv2code.com");

    // create the instructor detail
    InstructorDetail tempInstructorDetail = new InstructorDetail("http://www.luv2code.com/youtube",
      "Luv 2 code!!!");

     */

    Instructor tempInstructor2 = new Instructor("Madhu", "Patel", "madhu.patel@luv2code.com");

    // create the instructor detail
    InstructorDetail tempInstructorDetail2 = new InstructorDetail("http://www.luv2code.com/you-tube",
      "Guitar!!!");


    // associate these objects together
    tempInstructor2.setInstructorDetail(tempInstructorDetail2);

    // save the instructor
    //
    // NOTE: this will also save the details object
    // because of cascadeType.ALL
    //
    System.out.println("Saving instructor: " + tempInstructorDetail2);
    appDAO.save(tempInstructor2);

    System.out.println("Done!");
  }
}
