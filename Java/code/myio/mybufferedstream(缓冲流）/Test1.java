package com.stu.mybufferedstream1;

import java.io.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;

public class Test1 {
    static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new FileReader("a.txt"));
        BufferedWriter bw = new BufferedWriter(new FileWriter("b.txt"));

        String line ;
        ArrayList<String> list = new ArrayList<>();

        while((line = br.readLine()) != null){
            list.add(line);
        }

        Collections.sort(list, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {

                int i1 = Integer.parseInt(o1.split("\\.")[0]);
                int i2 = Integer.parseInt(o2.split("\\.")[0]);

                return i1-i2;
            }
        });

        System.out.println(list);

        for (String str : list) {
            bw.write(str);
            bw.newLine();
        }

        bw.close();
        br.close();
    }
}
