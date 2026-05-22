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

			createInstructor(appDao);

		};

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
