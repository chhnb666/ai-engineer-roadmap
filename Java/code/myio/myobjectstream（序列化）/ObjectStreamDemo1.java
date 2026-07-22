package com.stu.myobjectstream;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class ObjectStreamDemo1 {
    public static void main(String[] args) throws IOException {

        Student stu = new Student("zhangshan",18);

        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("c.txt"));

        oos.writeObject(stu);

        oos.close();
    }
}
