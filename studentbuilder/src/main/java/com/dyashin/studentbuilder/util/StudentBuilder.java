package com.dyashin.studentbuilder.util;

import com.dyashin.studentbuilder.entity.Student;

public class StudentBuilder {
    private String name;
    private int  age;
    private String department;

    public StudentBuilder name(String name)
    {
        this.name=name;
        return this;
    }
    public StudentBuilder age(int age)
    {
        this.age=age;
        return this;
    }
    public StudentBuilder department(String department)
    {
        this.department=department;
        return this;
    }
    public Student build()
    {
        return new Student(name,age,department);
    }
}
