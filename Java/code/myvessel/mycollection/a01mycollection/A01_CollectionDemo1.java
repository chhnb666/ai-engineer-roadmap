package com.stu.mycollection.a01mycollection;

import java.util.ArrayList;
import java.util.Collection;

public class A01_CollectionDemo1 {
    public static void main(String[] args) {

        Collection<String> coll = new ArrayList<>();

        coll.add("aaa");
        coll.add("ccc");//添加
        coll.add("bbb");
        coll.add("ccb");

        System.out.println(coll);

        coll.clear();   //清空

        coll.remove("ccb");  //删除

        boolean cb = coll.contains("cb"); //判断集合中是否包含"cb"
        System.out.println(cb);

        boolean empty = coll.isEmpty();//判断集合是否为空
        System.out.println(empty);
        int size = coll.size();
        System.out.println(size);//获取集合长度


        System.out.println(coll);
    }
}
