package com.stu.mycollection.a04myset;

import java.util.HashSet;
import java.util.Set;

public class A02HashSetDemo1 {
    static void main(String[] args) {

        Student s1 = new Student("妍妍",18);
        Student s2 = new Student("花花",18);
        Student s3 = new Student("花花",17);

        Set<Student> set = new HashSet<>();

        set.add(s1);
        set.add(s2);
        set.add(s3);
        System.out.println( set);

        set.forEach(s -> System.out.println(s));
    }
}
