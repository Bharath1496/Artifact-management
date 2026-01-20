package com.dyashin.studentapplication;

import com.dyashin.studentbuilder.entity.Student;
import com.dyashin.studentbuilder.util.StudentBuilder;
import com.dyashin.studentfactory.service.StudentFactory;
import com.dyashin.studentfactory.service.StudentInit;

public class StudentAppliaction {
    public static void main(String[] args) {
        //accessing project 2
        StudentInit student=StudentFactory.getInstance("custom","ram",22,"cs");
        System.out.println(student.createStudent());

        //accessing project 1
        Student studdent1=new StudentBuilder()
                .name("ullas")
                .age(33)
                .department("ec")
                .build();
        System.out.println(studdent1);

    }
}
