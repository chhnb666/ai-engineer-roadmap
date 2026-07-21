package com.stu.mycollection.a02mylist;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.Consumer;

public class A02_ListDemo2 {
    public static void main(String[] args) {

        List<String> list = new ArrayList<>();
        list.add("aaa");
        list.add("bbb");
        list.add("ccc");
        list.add("ddd");

        //1.迭代器
//        Iterator<String> it = list.iterator();
//
//        while(it.hasNext()){
//            String str = it.next();
//            System.out.println(str);
//        }

        //2.增强for
        //下面的s为第三方迭代变量
        //s依次表示list集合中的元素
//        for (String s : list) {
//            System.out.println(s);
//        }

        //3.lambda
        //forEach方法的底层是一个循环遍历，依次获取集合中的元素
        //并把元素传递给Consumer接口的accept方法

        //list.forEach( s -> System.out.println(s) );


        //4.普通for
        /*for (int i = 0; i < list.size(); i++) {
            String s = list.get(i);
            System.out.println(s);
        }*/

        //5.列表迭代器

        ListIterator<String> it = list.listIterator();

        while(it.hasNext()){
            String s = it.next();

            if("bbb".equals(s)){
                it.add("eee");
            }
            System.out.println(s);
        }

        System.out.println(list);
    }
}
