package com.stu.mybytestream1;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

public class BysStreamDemo3 {
    public static void main(String[] args) throws IOException {

        FileOutputStream fos = new FileOutputStream("a.txt",true);

        String str = "kskbl,zdjd,wk,zkbl";
        byte[] arr = str.getBytes();
        System.out.println(Arrays.toString(arr));
        fos.write(arr);

        String wrap= "\r\n";
        byte[] arr1 = wrap.getBytes();
        fos.write(arr1);

        String str1 = "mp,wzbyqsl,nmzswpwzdsbll";
        byte[] arr2 = str1.getBytes();
        fos.write(arr2);

        fos.close();
    }
}
