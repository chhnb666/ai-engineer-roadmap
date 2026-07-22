package com.stu.mybytestream2;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteStreamDemo6 {
    public static void main(String[] args){


        long start = System.currentTimeMillis();

        FileInputStream fis = null;
        FileOutputStream fos = null;


        try {
            fis = new FileInputStream("C:\\Users\\Administrator\\Videos\\屏幕录制\\movie.mp4.mp4");
            fos = new FileOutputStream("copy.mp4");

            byte[] bytes = new byte[1024*1024*5];
            int len;

            while ((len = fis.read(bytes)) != -1){
                fos.write(bytes,0,len);
            }


        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                fis.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            try {
                fos.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        long end = System.currentTimeMillis();
        System.out.println(end - start);
    }
}
