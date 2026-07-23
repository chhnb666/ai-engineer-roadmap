package com.stu.mymap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class A03_MapDemo3 {
    static void main(String[] args) {

        //1.通过键值对获取键和值

        Map<String,String> map = new HashMap<>();

        map.put("妍妍","花花");
        map.put("小妍妍","小花海");
        map.put("妍博","花海");
        map.put("博博","海海");

        Set<Map.Entry<String, String>> entries = map.entrySet();

//        for (Map.Entry<String, String> entry : entries) {
//            String key = entry.getKey();
//            String value = entry.getValue();
//
//            System.out.println(key + "=" + value);
//        }

//        Iterator<Map.Entry<String, String>> it = entries.iterator();
//
//        while(it.hasNext()){
//            Map.Entry<String, String> next = it.next();
//            String key = next.getKey();
//            String value = next.getValue();
//            System.out.println(key + "=" + value);
//        }

        entries.forEach(entry -> System.out.println(entry.getKey() + "=" + entry.getValue()));



    }

}
