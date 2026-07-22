package com.stu.mycharstream1;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class CharStreamDemo4 {
    static void main(String[] args) throws IOException {

        FileReader fr = new FileReader("a.txt");

        int b1 = fr.read();
        System.out.println(b1);

        int b2 = fr.read();
        System.out.println(b2);

        int b3 = fr.read();
        System.out.println(b3);
        System.out.println(( char)b3);

        int b4 = fr.read();
        System.out.println(b4);
        System.out.println(( char)b4);

        fr.close();
    }
}
