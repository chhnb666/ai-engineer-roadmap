package com.stu.mycollection.a03mygenerics;

public class GenericsDemo2 {
    static void main(String[] args) {

        MyArrayList<String> list = new MyArrayList<>();

        list.add("666");
        list.add("78");
        list.add("91");
        list.add("cb");

        System.out.println(list);

        String string = list.toString();
        System.out.println(string);

    }
}
