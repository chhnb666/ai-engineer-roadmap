package com.stu.mycollection.a03mygenerics;

import java.util.ArrayList;
import java.util.Iterator;

public class GenericsDemo1 {
    public static void main(String[] args) {

        ArrayList list = new ArrayList();

        list.add(111);
        list.add("aaa");
        list.add(new Student("盐巴",18));

        Iterator it = list.iterator();

        while (it.hasNext()){
            Object obj = it.next();
            System.out.println(obj);
        }
    }
}
