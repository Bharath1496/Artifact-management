package com.dyashin.studentfactory.service.impl;

import com.dyashin.studentbuilder.entity.Student;
import com.dyashin.studentbuilder.util.StudentBuilder;
import com.dyashin.studentfactory.service.StudentInit;

public class DefaultInit implements StudentInit {

    public Student createStudent() {
        Student student = new StudentBuilder()
                .name("ullas")
                .age(22)
                .department("ec")
                .build();
        return student;
    }
}
