package com.stu.mymap;

import java.util.*;

public class A06_HashMapDemo2 {
    static void main(String[] args) {

        String[] arr = {"A","B","C","D"};

        ArrayList<String> list = new ArrayList<>();
        Random r = new Random();
        for (int i = 0; i < 80 ; i++) {
            int index = r.nextInt(arr.length);
            list.add(arr[ index]);
        }

        HashMap<String,Integer> hm = new HashMap<>();
        for (String name : list) {
            if(hm.containsKey( name)){
                Integer i = hm.get(name);
                hm.put(name,i+1);
            }else {
                hm.put(name,1);
            }
        }

        System.out.println(hm);
        System.out.println("A:" + hm.get("A"));
        System.out.println("B:" + hm.get("B"));
        System.out.println("C:" + hm.get("C"));
        System.out.println("D:" + hm.get("D"));

        int max = hm.get("A");
        String maxName = "A";

        for (Map.Entry<String, Integer> stringIntegerEntry : hm.entrySet()) {
            if (stringIntegerEntry.getValue() > max){
                max = stringIntegerEntry.getValue();
                maxName = stringIntegerEntry.getKey();
            }
        }
        System.out.println( maxName + max);

        for (Map.Entry<String, Integer> stringIntegerEntry : hm.entrySet()) {
            if(stringIntegerEntry.getValue() == max){
                System.out.println(stringIntegerEntry.getKey());
            }
        }

    }
}
