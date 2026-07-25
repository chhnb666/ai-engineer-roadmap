package com.stu.mystream;

import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

public class ImmutableDemo1 {
    public static void main(String[] args) {

        List<String> list = List.of("妍妍", "小妍妍", "妍博", "博博");

        for (String s : list) {
            System.out.println(s);
        }

        Iterator<String> it = list.iterator();

        while (it.hasNext()){
            String s = it.next();
            System.out.println(s);
        }

        list.forEach(s ->System.out.println(s) );

    }


}
