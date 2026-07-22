package com.stu.mybytestream1;

import java.io.FileOutputStream;
import java.io.IOException;

public class BysStreamDemo2 {
    public static void main(String[] args) throws IOException {
        FileOutputStream fos = new FileOutputStream("a.txt");

//        fos.write(97);
//        fos.write(98);

        byte[] bytes = {97,98,99,100,101};

        fos.write(bytes,0,5);
        fos.close();
    }
}
