package com.seha.jpamappings.dao;

import com.seha.jpamappings.entity.Instructor;
import com.seha.jpamappings.entity.InstructorDetail;

public interface AppDao {

    void save(Instructor instructor);
    Instructor findInstructorById(int id);
    void deleteInstructorById(int id);

    InstructorDetail findInstructorDetailById(int id);
    void deleteInstructorDetailById(int id);


}
