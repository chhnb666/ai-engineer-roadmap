package com.stu.myobjectstream;

import java.io.Serial;
import java.io.Serializable;

//其为标记型接口，里面没有抽象方法
//实现这个接口，表示该类可以被序列化


public class Student implements Serializable {


    private static final long serialVersionUID = -141533271260768415L;
    private String name;
    private int age;

    public Student( String name,int age) {
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{name = " + name + ", age = " + age + "}";
    }
}
