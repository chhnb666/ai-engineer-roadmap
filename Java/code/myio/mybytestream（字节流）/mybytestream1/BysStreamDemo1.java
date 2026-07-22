package com.stu.mybytestream1;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class BysStreamDemo1 {
    public static void main(String[] args) throws IOException {


        FileOutputStream fos = new FileOutputStream(new File(""));

        fos.write(57);
        fos.write(55);
        fos.close();

    }
}
