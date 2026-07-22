package com.stu.myobjectstream.test;

import java.io.*;
import java.util.ArrayList;

public class Test2 {
    static void main() throws IOException, ClassNotFoundException {

        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("c.txt"));

        ArrayList<Student> list = (ArrayList<Student>) ois.readObject();

        for(Student student : list){
            System.out.println(student);
        }


        ois.close();

    }
}
