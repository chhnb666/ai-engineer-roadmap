package com.stu.mycollection.a01mycollection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Consumer;

public class A01_CollectionDemo4 {
    static void main(String[] args) {

        Collection<String> coll = new ArrayList<>();
        coll.add("xiaoyanyan");
        coll.add("xiaoyanbo");
        coll.add("xiaohauhai");

        coll.forEach(s -> System.out.println(s) );
    }
}
