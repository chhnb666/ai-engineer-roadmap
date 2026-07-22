package com.stu.myobjectstream.test;

import java.io.Serial;
import java.io.Serializable;

public class Student implements Serializable {

    @Serial
    private static final long serialVersionUID = 3794287077224565695L;
    private  String name;
    private int abe;

    public Student(int abe, String name) {
        this.abe = abe;
        this.name = name;
    }

    public int getAbe() {
        return abe;
    }

    public void setAbe(int abe) {
        this.abe = abe;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "abe=" + abe +
                ", name='" + name + '\'' +
                '}';
    }
}
