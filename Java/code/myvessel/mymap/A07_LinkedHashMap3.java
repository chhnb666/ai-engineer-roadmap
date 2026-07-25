package com.stu.mymap;

import java.util.LinkedHashMap;
import java.util.Map;

public class A07_LinkedHashMap3 {
    public static void main(String[] args) {

        LinkedHashMap<String,Integer> map = new LinkedHashMap<>();
        map.put("a",1);
        map.put("b",2);
        map.put("c",3);

        System.out.println( map);

        map.forEach((key, value) -> System.out.println(key + ":" + value));

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            String key = entry.getKey();
            Integer value = entry.getValue();
            System.out.println(key + ":" + value);

        }


    }
}
