package com.stu.mycollection.a01mycollection;

import java.util.ArrayList;
import java.util.Collection;

public class A01_CollectionDemo3 {
    static void main(String[] args) {

        Collection<String> coll = new ArrayList<>();
        coll.add("xiaoyanyan");
        coll.add("xiaoyanbo");
        coll.add("xiaohauhai");

        for (String s : coll) {
            System.out.println(s);
        }
    }
}
