package com.seha.jpamappings.dao;

import com.seha.jpamappings.entity.Course;
import com.seha.jpamappings.entity.Instructor;
import com.seha.jpamappings.entity.InstructorDetail;
import com.seha.jpamappings.entity.Student;

import java.util.List;

public interface AppDao {

    void save(Instructor instructor);
    void save(Course course);


    Instructor findInstructorById(int id);
    Instructor findInstructorByIdJoinFetch(int id);
    InstructorDetail findInstructorDetailById(int id);
    Course findCourseById(int id);
    List<Course> findCoursesByInstructorId(int id);
    Course findCourseAndReviewsByCourseId(int id);


    void update(Instructor instructor);
    void update(Course course);


    void deleteInstructorDetailById(int id);
    void deleteInstructorById(int id);
    void deleteCourseById(int id);

    Course findCourseAndStudentsByCourseId(int id);
    Student findStudentAndCoursesByStudentId(int id);

    void update(Student student);

    void deleteStudentById(int id);


}
