package com.stu.mycollection.a01mycollection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class A01_CollectionDemo2 {
    public static void main(String[] args) {

        Collection<String> coll = new ArrayList<>();

        coll.add("康");
        coll.add("神");
        coll.add("开");
        coll.add("播");
        coll.add("了");
        coll.add("了");
        coll.add("？");
        coll.add("\n");
        coll.add("真");
        coll.add("的");
        coll.add("假");
        coll.add("的");

        Iterator<String> it = coll.iterator();

        //迭代器只能遍历单列数组collection类
        //迭代器可看作创造了一个指针
        //迭代器默认指向0索引
        //it.hasNext()  判断当前索引是否有元素
        while(it.hasNext()){
            System.out.print(it.next());//获取当前索引的元素并移动指针
        }


    }
}
