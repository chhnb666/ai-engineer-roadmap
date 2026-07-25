package com.stu.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Test3 {
    private static final Random RANDOM = new Random();
    private static ArrayList<String> remaining = new ArrayList<>();

    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "曹操", "袁绍", "董卓", "吕布", "孙权", "刘备", "赵云", "大乔", "貂蝉", "小乔");

        for (int i = 0; i < 20; i++) {
            System.out.println(getRandomName(list));
        }
    }

    public static String getRandomName(ArrayList<String> list) {
        if (remaining.isEmpty()) {
            remaining = new ArrayList<>(list);
        }

        int index = RANDOM.nextInt(remaining.size());
        return remaining.remove(index);
    }
}
