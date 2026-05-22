package com.seha.jpamappings.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "course")
public class Course {

    //annotate the class as an entity and map it to db table, //annotate the fields with db column names
    //create constructors, //generate getters and setters, //override toString method

    @Column(name = "id")
    private int id;

    @Column(name = "title")
    private String title;




}
