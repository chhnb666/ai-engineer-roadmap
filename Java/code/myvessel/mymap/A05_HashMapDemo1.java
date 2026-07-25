package com.stu.mymap;

import java.util.HashMap;
import java.util.Map;

public class A05_HashMapDemo1 {
    public static void main(String[] args){

        HashMap<Student,String> map = new HashMap<>();
        Student s1 = new Student("小妍妍",20);
        Student s2 = new Student("小花花",18);
        Student s3 = new Student("小盐巴",20);
        Student s4 = new Student("小花海",18);

        map.put(s1,"郑州");
        map.put(s2,"上海");
        map.put(s3,"北京");
        map.put(s4,"广州");

//        1map.forEach((Student key, String value) -> System.out.println(key + "位于" + value));

//       2 Set<Student> keys = map.keySet();
//        for (Student key : keys) {
//            String s = map.get(key);//通过键获取值
//            System.out.println(key + "位于" + s);
//        }

        //3

        for (Map.Entry<Student, String> entry : map.entrySet()) {
            Student key = entry.getKey();
            String value = entry.getValue();
            System.out.println(key + "位于" + value);
        }


    }
}
