package com.stu.myconverStreamDemo1;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.Charset;

public class ConvertStream2 {
    static void main(String[] args) throws IOException {

        FileReader fr = new FileReader("b1.txt", Charset.forName("GBK"));
        FileWriter fw = new FileWriter("c.txt",Charset.forName("UTF-8"));

//        int a;
//        byte [] bytes = new byte[1024];
//
//        while ((a = fr.read()) != -1){
//            fw.write(a);
//        }


        int len;
        char[] chars = new char[2];
        String a;


        while ((len = fr.read(chars)) != -1){
            fw.write(chars);
        }

        fw.close();
        fr.close();
    }
}
