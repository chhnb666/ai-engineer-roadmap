package com.stu.mybufferedstream1;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class BufferedStream2 {
    static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new FileReader("a.txt"));

        String s = br.readLine();
        System.out.println(s);


        String s1 = br.readLine();
        System.out.println(s1);

        br.close();

    }
}
