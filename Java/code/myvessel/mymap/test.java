package com.stu.mymap;

import java.util.concurrent.ConcurrentHashMap;

public class test {
    static void main(String[] args) {

        int [] nums = {6,9,13,19,15};
        int target = 21;

        int[] ints = twoSum(nums, target);
        System.out.println("[" + ints[0] + "," + ints[1] + "]");

    }

    public static int[] twoSum(int[]a,int b){

        int c1 = 0;
        int c2 = 0;
        for(int i = 0 ;i < a.length-1 ;i++){
            for (int j = 0; j < a.length; j++) {
                if(a[i] + a[j] == b){
                   c1 = a[i];
                   c2 = a[j];
                }
            }
        }
        return new int[]{c1,c2};



    }
}
