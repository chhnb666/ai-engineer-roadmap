package com.stu.mybytestream2;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteStreamDemo3 {
    public static void main(String[] args) throws IOException {

        FileInputStream fis = new FileInputStream("C:\\Users\\Administrator\\Pictures\\Screenshots\\屏幕截图 2026-05-31 170553.png");
        FileOutputStream  fos = new FileOutputStream("copy.png");

        int b;
        while ((b = fis.read()) != -1 ){
            fos.write(b);
        }

        fos.close();
        fis.close();
    }
}
