package com.stu.mybufferedstream1;

import java.io.*;

public class BufferedStream1 {
    public static void main(String[] args) throws IOException {

        BufferedInputStream bis = new BufferedInputStream(new FileInputStream("a.txt"));
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("b.txt"));

        long l = System.currentTimeMillis();

        int b;
        int len;
        byte []bytes = new byte [1034];

        while((len = bis.read(bytes)) != -1){
            bos.write(bytes);
        }

        bos.close();
        bis.close();

        long l1 = System.currentTimeMillis();
        System.out.println((l1 - l) / 1000.0000 + "秒");
    }
}
