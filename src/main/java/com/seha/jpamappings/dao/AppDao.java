package com.seha.jpamappings.dao;

import com.seha.jpamappings.entity.Course;
import com.seha.jpamappings.entity.Instructor;
import com.seha.jpamappings.entity.InstructorDetail;

import java.util.List;

public interface AppDao {

    void save(Instructor instructor);
    Instructor findInstructorById(int id);
    void deleteInstructorById(int id);

    InstructorDetail findInstructorDetailById(int id);
    void deleteInstructorDetailById(int id);

    List<Course> findCoursesByInstructorId(int id);
    Instructor findInstructorByIdJoinFetch(int id);

    void update(Instructor instructor);
    void update(Course course);
    Course findCourseById(int id);



}
