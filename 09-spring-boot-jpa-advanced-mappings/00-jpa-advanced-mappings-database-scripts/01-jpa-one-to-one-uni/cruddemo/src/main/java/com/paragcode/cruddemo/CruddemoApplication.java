package com.paragcode.cruddemo;

import com.paragcode.cruddemo.dao.AppDAO;
import com.paragcode.cruddemo.entity.Instructor;
import com.paragcode.cruddemo.entity.InstructorDetail;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(AppDAO appDAO) {
		return runner -> {
	//		createInstructor(appDAO);

	//		findInstructor(appDAO);

			deleteInstructor(appDAO);		
		};
	}

	private void deleteInstructor(AppDAO appDAO) {
		int theId = 1;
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
