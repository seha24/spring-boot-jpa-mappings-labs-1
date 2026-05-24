package com.seha.jpamappings;

import com.seha.jpamappings.dao.AppDao;
import com.seha.jpamappings.entity.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class JpaMappingsLabs1Application {

	public static void main(String[] args) {
		SpringApplication.run(JpaMappingsLabs1Application.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(AppDao appDao) {

		return runner -> {
			//---1
			//createInstructor(appDao); //findInstructor(appDao); //deleteInstructor(appDao); //findInstructorDetail(appDao); //deleteInstructorDetail(appDao); //createInstructorWithCourses(appDao);
			//findInstructorWithCourses(appDao); //findCourseForInstructor(appDao); //findInstructorWithCourseJoinFetch(appDao); //updateInstructor(appDao); //updateCourse(appDao); //deleteInstructor(appDao); //deleteCourse(appDao);

			//---2
			//createCourseAndReviews(appDao); //retrieveCourseAndReviews(appDao); //deleteCourseAndReviews(appDao);

			//---3
			//createCourseAndStudents(appDao);
			//findCourseAndStudents(appDao);
			//findStudentAndCourses(appDao);
			//addMoreCoursesForStudents(appDao);


			//deleteCourse(appDao);
			deleteStudent(appDao);

		};
	}

	private void deleteStudent(AppDao appDao) {
		int id1 = 1;
		System.out.println("deleting student by id:" + id1);

		appDao.deleteStudentById(id1);

		System.out.println("student with id: " + id1 + ", is deleted.");

	}

	private void addMoreCoursesForStudents(AppDao appDao) {

		int id1 = 2;
		Student student1 = appDao.findStudentAndCoursesByStudentId(id1);

		//add more courses to the student
		student1.addCourse(new Course("python the complete guide"));
		student1.addCourse(new Course("qt6 - advanced"));

		System.out.println("updating student..." + "\n\t" + student1 + "\n\t" + student1.getCourses());

		appDao.update(student1);
		System.out.println("Done!");
	}

	private void findStudentAndCourses(AppDao appDao) {

		int id1 = 2;
		var Student1 = appDao.findStudentAndCoursesByStudentId(id1);

		System.out.println("retrieved student:\n\t" + Student1 + "\n\t" + Student1.getCourses());
		System.out.println("Done!");

	}

	private void findCourseAndStudents(AppDao appDao) {

		int id1 = 10;
		var course1 = appDao.findCourseAndStudentsByCourseId(id1);

		System.out.println("retrieved course:\n\t" + course1 + "\n\t" + course1.getStudents());
		System.out.println("Done!");
	}

	private void createCourseAndStudents(AppDao appDao) {

		//create course
		Course course1 = new Course("java bootcamp");

		//create students
		Student student1 = new Student("Edward","Newgate","newgate@seha.com");
		Student student2 = new Student("Marshall","Teach","teach@seha.com");

		//add students to the course
		course1.addStudent(student1);
		course1.addStudent(student2);

		//save course and associated students
		System.out.println("course details:\n\t" + course1 + "\n\t" + course1.getStudents());

		System.out.println("saving the course...");
		appDao.save(course1);

		System.out.println("Done!");
	}

	private void deleteCourseAndReviews(AppDao appDao) {

		int id1 = 10;
		System.out.println("deleting course with id:" + id1);
		appDao.deleteCourseById(id1);
		System.out.println("Done!");
	}

	private void retrieveCourseAndReviews(AppDao appDao) {
		int id1 = 10;
		System.out.println("retrieving course with id:" + id1);

		//get course [bypass the lazy loading with JOIN FETCH]
		Course course1 = appDao.findCourseAndReviewsByCourseId(id1);

		System.out.println(course1);
		System.out.println(course1.getReviews());

		System.out.println("Done!");
	}

	private void createCourseAndReviews(AppDao appDao) {
		//create a course
		Course course1 = new Course("Spring Ai for beginner");

		//add some reviews
		course1.addReview(new Review("The instructor has a great way of breaking down difficult concepts."));
		course1.addReview(new Review("WOW! I wish all courses were made this way. Very engaging and fun."));
		course1.addReview(new Review("Great course to build a strong foundation!"));

		//save the course
		System.out.println("saving the course...");
		System.out.println(course1);
		System.out.println(course1.getReviews());

		appDao.save(course1);
		System.out.println("Done!");
	}

	private void deleteCourse(AppDao appDao) {
		int id1 = 10;
		System.out.println("deleting course by id:" + id1);

		appDao.deleteCourseById(id1);

		System.out.println("course with id: " + id1 + ", is deleted.");
	}

	private void updateCourse(AppDao appDao) {
		int id1 = 10;

		System.out.println("finding course by id:" + id1);
		Course course1 = appDao.findCourseById(id1);

		//update course
		course1.setTitle("world atlas - libertalia");

		appDao.update(course1);
		System.out.println("Done!");

	}

	private void updateInstructor(AppDao appDao) {
		int id1 = 1;

		System.out.println("finding instructor by id:" + id1);
		Instructor instructor1 = appDao.findInstructorById(id1);

		//update instructor
		instructor1.setFirstName("William");
		instructor1.setLastName("Kidd");
		instructor1.setEmail("kidd@seha.com");

		appDao.update(instructor1);
		System.out.println("Done!");
	}

	private void findInstructorWithCourseJoinFetch(AppDao appDao) {
		int id1 = 1;
		System.out.println("finding instructor by id:" + id1);

		Instructor instructor1 = appDao.findInstructorByIdJoinFetch(id1);

		System.out.println("instructor by id:" + id1 +": " + instructor1);
		System.out.println("courses associated to the instructor : " + instructor1.getCourses());
	}

	private void findCourseForInstructor(AppDao appDao) {

		int id1 = 1;
		System.out.println("finding instructor by id:" + id1);

		Instructor instructor1 = appDao.findInstructorById(id1);

		//Fetch type is Lazy
		System.out.println("finding courses for instructor by id:" + id1);
		List<Course> courses1 = appDao.findCoursesByInstructorId(id1);
		instructor1.setCourses(courses1);

		System.out.println("instructor by id:" + id1 +": " + instructor1);
		System.out.println("courses associated to the instructor : " + instructor1.getCourses());
	}


	private void findInstructorWithCourses(AppDao appDao) {
		int id1 = 1;
		System.out.println("finding instructor by id:" + id1);

		Instructor instructor1 = appDao.findInstructorById(id1);

		System.out.println("instructor by id:" + id1 +": " + instructor1);
		//System.out.println("courses associated to this : " + instructor1.getCourses());

		System.out.println("Done!");
	}

	private void createInstructorWithCourses(AppDao appDao) {
		//create Instructor object
		Instructor instructor1 = new Instructor("Edward", "Teach", "teach@seha.com");
		//Instructor instructor1 = new Instructor("Samuel", "Bellamy", "bellamy@seha.com");

		//create InstructorDetail object
		InstructorDetail instructorDetail1 = new InstructorDetail("https://www.Pirate-Island.com/youtube", "Davy Back Fight");
		//InstructorDetail instructorDetail1 = new InstructorDetail("https://www.Nassau-Island.com/youtube", "sailing ");

		//associate the objects
		instructor1.setInstructorDetail(instructorDetail1);

		//create some courses
		Course course1 = new Course("privateer for dummies");
		Course course2 = new Course("code of conduct - pocket guide");

		//add courses to instructor
		instructor1.add(course1);
		instructor1.add(course2);

		//save instructor	[courses are also saved in db, since we are using CascadeType.PERSIST]
		System.out.println("saving instructor...:\t" + instructor1);
		System.out.println("courses to save:\t" + instructor1.getCourses());
		appDao.save(instructor1);

		System.out.println("done!");
	}



	private void deleteInstructorDetail(AppDao appDao) {
		int id1 = 8;
		System.out.println("deleting instructorDetail by id:" + id1);
		appDao.deleteInstructorDetailById(id1);
		System.out.println("instructorDetail with id: " + id1 + ", is deleted.");
	}

	private void findInstructorDetail(AppDao appDao) {
		int id1 = 3;
		System.out.println("finding instructorDetail by id:" + id1);

		InstructorDetail instructorDetail1 = appDao.findInstructorDetailById(id1);

		System.out.println("instructorDetail: " + instructorDetail1);
		System.out.println("instructorDetail associated instructor: " + instructorDetail1.getInstructor());
	}

	private void deleteInstructor(AppDao appDao) {
		int id1 = 1;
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
		//Instructor instructor1 = new Instructor("Edward", "Teach", "teach@seha.com");
			Instructor instructor1 = new Instructor("Samuel", "Bellamy", "bellamy@seha.com");

		//create InstructorDetail object
		//InstructorDetail instructorDetail1 = new InstructorDetail("https://www.Pirate-Island.com/youtube", "Davy Back Fight");
			InstructorDetail instructorDetail1 = new InstructorDetail("https://www.Nassau-Island.com/youtube", "sailing ");

		//associate the objects
		instructor1.setInstructorDetail(instructorDetail1);

		//save instructor
		System.out.println("saving instructor...:\t" + instructor1);
		appDao.save(instructor1);
		System.out.println("done!");
	}

}
