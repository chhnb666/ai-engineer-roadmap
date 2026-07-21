package com.stu.mycollection;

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

        boolean cb = coll.contains("cb"); //判断
        System.out.println(cb);


        System.out.println(coll);
    }
}
