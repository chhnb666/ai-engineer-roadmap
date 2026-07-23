package com.stu.mymap;

import java.util.HashMap;
import java.util.Map;

public class A01_MapDemo1 {
    static void main(String[] args) {

        Map<String,String> map = new HashMap<>();

        //1.put:  键不存在时添加元素（返回null）；键存在时覆盖(返回被覆盖的元素)
        map.put("妍妍","花花");
        map.put("小妍妍","小花海");
        map.put("妍博","花海");
        map.put("博博","海海");

//        System.out.println( map);

//        String s = map.remove("妍妍");//2.remove  删除键为妍妍的元素并返回被删除的值
//        System.out.println(s);
//
//        System.out.println( map);
//
//        map.clear();//3.clear清空
//        System.out.println( map);

//        boolean keyResult = map.containsKey("妍妍");//4.containsKey   判断键是否存在
//        System.out.println(keyResult);
//
//        boolean valueResult = map.containsValue("花花");//5.containsValue  判断值是否存在
//        System.out.println(valueResult);
//
//        System.out.println(map);
        boolean result = map.isEmpty();//6.isEmpty  判断集合是否为空
        System.out.println(result);

        int size = map.size();//7.size  获取集合长度
        System.out.println(size);

        System.out.println(map);

    }
}
