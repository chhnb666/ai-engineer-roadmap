package com.stu.myobjectstream.test;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class Test1 {
    static void main(String[] args) throws IOException {

        Student s1 = new Student(18,"yanbo");
        Student s2 = new Student(18,"huahai");
        Student s3 = new Student(18,"yanyan");

        ArrayList <Student> list = new ArrayList();

        list.add(s1);
        list.add(s2);
        list.add(s3);

        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("c.txt"));

        oos.writeObject(list);

        oos.close();
    }
}
