package com.seha.jpamappings.dao;

import com.seha.jpamappings.entity.Course;
import com.seha.jpamappings.entity.Instructor;
import com.seha.jpamappings.entity.InstructorDetail;
import com.seha.jpamappings.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class AppDaoImpl implements AppDao{

    EntityManager entityManager;

    //constructor injection

    //@Autowired
    public AppDaoImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    @Transactional
    public void save(Instructor instructor) {
        entityManager.persist(instructor);
    }

    @Override
    public Instructor findInstructorById(int id) {

        return entityManager.find(Instructor.class, id);
    }

    @Override
    @Transactional
    public void deleteInstructorById(int id) {
        Instructor instructor1 = entityManager.find(Instructor.class, id);

        //get the list of courses
        List<Course> courses = instructor1.getCourses();

        //break association of the course with the instructor
        for (var course : courses) {
            course.setInstructor(null);
        }

        entityManager.remove(instructor1);
    }

    @Override
    public InstructorDetail findInstructorDetailById(int id) {
        return entityManager.find(InstructorDetail.class, id);
    }

    @Override
    @Transactional
    public void deleteInstructorDetailById(int id) {
        InstructorDetail tempInstructorDetail1 = entityManager.find(InstructorDetail.class, id);

        // --- remove the associated object reference [break the bidirectional link]
        tempInstructorDetail1.getInstructor().setInstructorDetail(null);

        entityManager.remove(tempInstructorDetail1);
    }

    @Override
    public List<Course> findCoursesByInstructorId(int id) {

        //create query
        TypedQuery<Course> query = entityManager.createQuery(
                "FROM Course WHERE instructor.id = :data", Course.class);

        query.setParameter("data", id);

        //execution and return
        return query.getResultList();
    }

    @Override
    public Instructor findInstructorByIdJoinFetch(int id) {

        //create query  [i is alias for instructor]
        /*
        TypedQuery<Instructor> query = entityManager.createQuery(
                "SELECT i FROM Instructor i JOIN FETCH i.courses WHERE i.id = :data"
                , Instructor.class);
        */

        TypedQuery<Instructor> query = entityManager.createQuery(
                "SELECT i FROM Instructor i " +
                        "JOIN FETCH i.courses " +
                        "JOIN FETCH i.instructorDetail " +
                        "WHERE i.id = :data"
                , Instructor.class);

        query.setParameter("data", id);

        //execute and return an Instructor object
        return query.getSingleResult();
    }

    @Override
    @Transactional
    public void update(Instructor instructor) {
        entityManager.merge(instructor);
    }

    @Override
    @Transactional
    public void update(Course course) {
        entityManager.merge(course);
    }

    @Override
    public Course findCourseById(int id) {
        return entityManager.find(Course.class, id);
    }

    @Override
    @Transactional
    public void deleteCourseById(int id) {
        Course course1 = entityManager.find(Course.class, id);
        entityManager.remove(course1);
    }

    @Override
    @Transactional
    public void save(Course course) {
        entityManager.persist(course);
    }

    @Override
    public Course findCourseAndReviewsByCourseId(int id) {

        //create query
        TypedQuery<Course> query = entityManager.createQuery(
                "SELECT c FROM Course c " +
                        "JOIN FETCH c.reviews " +
                        "WHERE c.id = :data"
                , Course.class);

        query.setParameter("data", id);

        //execute and return
        return query.getSingleResult();
    }


    @Override
    public Course findCourseAndStudentsByCourseId(int id) {

        //create query
        TypedQuery<Course> query = entityManager.createQuery(
                "SELECT c FROM Course c " +
                        "JOIN FETCH c.students " +
                        "WHERE c.id = :data"
                , Course.class);

        query.setParameter("data", id);

        //execute and return
        return query.getSingleResult();
    }

    @Override
    public Student findStudentAndCoursesByStudentId(int id) {
        //create query
        TypedQuery<Student> query = entityManager.createQuery(
                "SELECT s FROM Student s " +
                        "JOIN FETCH s.courses " +
                        "WHERE s.id = :data"
                , Student.class);

        query.setParameter("data", id);

        //execute and return
        return query.getSingleResult();
    }

    @Override
    @Transactional
    public void update(Student student) {
        entityManager.merge(student);
    }

    @Override
    @Transactional
    public void deleteStudentById(int id) {
        Student student1 = entityManager.find(Student.class, id);
        entityManager.remove(student1);
    }
}

