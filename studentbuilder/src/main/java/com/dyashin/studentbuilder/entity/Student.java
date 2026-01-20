package com.dyashin.studentbuilder.entity;

public class Student {



    private String name;
    private Integer age;
    private String department;

    public Student(String name, Integer age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public Integer getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }
}
