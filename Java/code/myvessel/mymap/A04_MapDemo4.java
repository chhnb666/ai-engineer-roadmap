package com.stu.mymap;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class A04_MapDemo4 {
    static void main(String[] args) {

        Map<String,String> map =new HashMap<>();

        map.put("曹操","不可能绝对不可能");
        map.put("刘备","我二弟天下无敌");
        map.put("袁绍","我剑也未尝不利");

        map.forEach(new BiConsumer<String, String>() {
            @Override
            public void accept(String key, String value) {
                System.out.println(key + "=" + value);
            }
        });

        System.out.println("----------------------");

        map.forEach((String key, String value) -> {
                System.out.println(key + "=" + value);
            }
        );


        System.out.println("----------------------");

        map.forEach(( key,  value) -> System.out.println(key + "=" + value) );

    }
}
