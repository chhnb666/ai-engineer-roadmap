package com.stu.mystream;

import java.util.ArrayList;

public class StreamDemo1 {
    public static void main(String[] args) {

        ArrayList< String> list1 = new ArrayList<>();

        list1.add("小妍妍");
        list1.add("小妍");
        list1.add("小盐巴");
        list1.add("小妍博");
        list1.add("妍博");
        list1.add("妍妍");

//        System.out.print(list1 + "\n");
//
//        ArrayList<String> list2 = new ArrayList<>();
//
//        for(String name : list1){
//            if(name.startsWith("小")){
//                list2.add(name);
//            }
//        }
//
//        System.out.print(list2 + "\n");
//
//        ArrayList<String> list3 = new ArrayList<>();
//
//        for (String s : list2) {
//            if(s.startsWith("小妍")){
//                list3.add(s);
//            }
//        }
//
//        System.out.print(list3);


        list1.stream().filter(name->name.startsWith("小")).filter(name->name.startsWith("小妍")).forEach(name -> System.out.print(name + " "));

    }
}
