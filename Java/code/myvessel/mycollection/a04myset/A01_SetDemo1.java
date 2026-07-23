package com.stu.mycollection.a04myset;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Consumer;

public class A01_SetDemo1 {
    static void main(String[] args) {
        Set<String> set = new HashSet<>();

        set.add("妍妍");
        set.add("盐巴");

//        System.out.println( set);
//
//        for (String s : set) {
//            System.out.println(s);
//        }

//        Iterator<String> it = set.iterator();
//        while(it.hasNext()){
//            System.out.println(it.next());
//        }

        set.forEach(s -> System.out.println(s) );
    }
}
