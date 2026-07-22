package com.stu.mybytestream2;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteStreamDemo5 {
    public static void main(String[] args) throws IOException {


        long start = System.currentTimeMillis();

        FileInputStream fis = new FileInputStream("C:\\Users\\Administrator\\Videos\\屏幕录制\\movie.mp4.mp4");
        FileOutputStream fos = new FileOutputStream("copy.mp4");

        byte[] bytes = new byte[1024*1024*5];
        int len;

        while ((len = fis.read(bytes)) != -1){
            fos.write(bytes,0,len);
        }

        fos.close();
        fis.close();

        long end = System.currentTimeMillis();
        System.out.println(end - start);
    }
}
