package com.dyashin.studentfactory.service;

import com.dyashin.studentfactory.service.impl.CustomInit;
import com.dyashin.studentfactory.service.impl.DefaultInit;

public class StudentFactory  {

    public static StudentInit getInstance(String init, String name, int age, String department){

        if("custom".equals(init)){
            return new CustomInit(name, age, department);
        }else if("default".equals(init)){
            return new DefaultInit();
        }
        return new DefaultInit();
    }
}
