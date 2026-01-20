package com.dyashin.studentfactory.service.impl;

import com.dyashin.studentbuilder.entity.Student;
import com.dyashin.studentbuilder.util.StudentBuilder;
import com.dyashin.studentfactory.service.StudentInit;

public class CustomInit implements StudentInit {

    private final String name;
    private final int age;
    private final String department;

    public CustomInit(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }

    @Override
    public Student createStudent() {
        return new StudentBuilder()
                .name(name)
                .age(age)
                .department(department)
                .build();
    }
}
