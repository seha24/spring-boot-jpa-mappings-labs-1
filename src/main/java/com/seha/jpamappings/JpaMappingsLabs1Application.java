package com.seha.jpamappings;

import com.seha.jpamappings.dao.AppDao;
import com.seha.jpamappings.entity.Instructor;
import com.seha.jpamappings.entity.InstructorDetail;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class JpaMappingsLabs1Application {

	public static void main(String[] args) {
		SpringApplication.run(JpaMappingsLabs1Application.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(AppDao appDao) {

		return runner -> {

			//createInstructor(appDao);

			//findInstructor(appDao);

			deleteInstructor(appDao);


		};

	}

	private void deleteInstructor(AppDao appDao) {
		int id1 = 2;
		System.out.println("deleting instructor by id:" + id1);
		appDao.deleteInstructorById(id1);
		System.out.println("instructor with id: " + id1 + ", is deleted.");
	}

	private void findInstructor(AppDao appDao) {
		int id1 = 1;
		System.out.println("finding instructor by id:" + id1);
		Instructor instructor1 = appDao.findInstructorById(id1);
		System.out.println("instructor: " + instructor1);
		System.out.println("instructor associated details: " + instructor1.getInstructorDetail());
	}

	private void createInstructor(AppDao appDao) {
		//create Instructor object
		Instructor instructor1 = new Instructor("Edward", "Teach", "teach@seha.com");

		//create InstructorDetail object
		InstructorDetail instructorDetail1 = new InstructorDetail(
				"https://www.Pirate-Island.com/youtube",
				"Davy Back Fight");

		//associate the objects
		instructor1.setInstructorDetail(instructorDetail1);

		//save instructor
		System.out.println("saving instructor...:\t" + instructor1);
		appDao.save(instructor1);
		System.out.println("done!");
	}

}
