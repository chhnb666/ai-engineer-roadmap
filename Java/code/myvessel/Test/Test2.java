package com.stu.Test;

import java.util.*;

public class Test2 {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>();

        Collections.addAll(list,1,1,1,1,1,1,1);
        Collections.addAll(list,0,0,0);

        Collections.shuffle(list);


        ArrayList<String> broList = new ArrayList<>();
        ArrayList<String> girlList = new ArrayList<>();

        Collections.addAll(broList,"曹操","袁绍","董卓","吕布","孙权","刘备","赵云");
        Collections.addAll(girlList,"大乔","貂蝉","小乔");

        HashMap<String,Integer> map = new HashMap<>();

        for (String s : broList) {
            map.put(s,0);
        }

        for (String s : girlList) {
            map.put(s,0);
        }

        int b = 0;
        int s = 0;

        for (int j = 0; j < 1000; j++) {

            Random r = new Random();

            int i = r.nextInt(list.size());

            int number = list.get(i);
            if (number == 1) {

                Random r1 = new Random();
                int i1 = r1.nextInt(broList.size());
//                System.out.println(broList.get(i1));


                for (Map.Entry<String, Integer> entry : map.entrySet()) {
                    if(entry.getKey().equals(broList.get(i1))){
                        entry.setValue(entry.getValue() + 1);
                    }
                }



                b++;
            } else {
                Random r2 = new Random();
                int i2 = r2.nextInt(girlList.size());
//                System.out.println(girlList.get(i2));

                for (Map.Entry<String, Integer> entry : map.entrySet()) {
                    if(entry.getKey().equals(girlList.get(i2))){
                        entry.setValue(entry.getValue() + 1);
                    }
                }


                s++;
            }
        }

        System.out.println("bro:" + b/1000.0);
        System.out.println("girl:" + s/1000.0);

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
    }
}
