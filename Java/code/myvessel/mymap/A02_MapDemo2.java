package com.stu.mymap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class A02_MapDemo2 {

    //通过键迭代
    public static void main(String[] args) {

        Map<String,String> map = new HashMap<>();

        map.put("妍妍","花花");
        map.put("小妍妍","小花海");
        map.put("妍博","花海");
        map.put("博博","海海");

        //1.通过键获取值
        Set<String> keys = map.keySet();

//        for (String key : keys) {
//            String s = map.get(key);
//            System.out.println(key + "=" + s);
//        }

//        Iterator<String> it = keys.iterator();
//
//        while(it.hasNext()){
//            String key = it.next();
//            String s = map.get(key);
//            System.out.println(key + "=" + s);
//        }

        keys.forEach(key -> System.out.println(key + "=" + map.get(key)));


    }
}
