package com.stu.mycharstream1;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class CharStreamDemo1 {
    public static void main(String[] args) throws IOException {

        FileReader fr = new FileReader("a.txt");
        int b;

        while((b = fr.read()) != -1){
            System.out.print((char)b);
        }

        fr.close();
    }
}
