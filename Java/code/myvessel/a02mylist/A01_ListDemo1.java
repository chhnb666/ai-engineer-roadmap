package com.stu.mycollection.a02mylist;


import java.util.ArrayList;
import java.util.List;

public class A01_ListDemo1 {
    public static void main(String[] args) {

        List<String> list = new ArrayList<>();

        list.add("aaa");//添加
        list.add("bbb");
        list.add("ccc");
        list.add("ddd");

//        System.out.println(list);
//
//        list.add(1,"eee");//添加元素到指定索引
//
//        System.out.println(list);
//
//        String remove = list.remove(1);//删除索引中的元素并返回被删除的元素
//
//        System.out.println(remove);
//        System.out.println(list);

        String e = list.set(1, "eee");//替换索引中的元素并返回被替换的元素

        System.out.println(e);
        System.out.println(list);

        String s = list.get(0);//获取索引中的元素
        System.out.println(s);

    }
}