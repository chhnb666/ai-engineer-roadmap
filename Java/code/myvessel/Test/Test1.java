package com.stu.Test;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Random;

public class Test1 {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"妍妍","小妍妍","小妍","小盐巴","小妍博");

        Random r = new Random();

        int index = r.nextInt(list.size());

        System.out.println(list.get(index));

        Collections.shuffle(list);

        System.out.println( list.get(0));
    }
}
