package com.stu.myconverStreamDemo1;

import java.io.*;

public class ConvertStream1 {
    static void main(String[] args) throws IOException {

        InputStreamReader isr = new InputStreamReader(new FileInputStream("b1.txt"),"GBK");
        FileReader fr = new FileReader ("b1.txt");

        int a;


        while ((a = fr.read()) != -1){
            System.out.print((char)a);
        }

        int ch;

        while((ch = isr.read()) != -1){
            System.out.print((char)ch );
        }

        fr.close();
        isr.close();
    }
}
