package com.seha.jpamappings.dao;

import com.seha.jpamappings.entity.Instructor;

public interface AppDao {

    void save(Instructor instructor);

    Instructor findInstructorById(int id);

    void deleteInstructorById(int id);
}
