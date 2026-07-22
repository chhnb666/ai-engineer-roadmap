package com.stu.mycharstream1;

import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;

public class CharStreamDemo3 {
    public static void main(String[] args) throws IOException {

        FileWriter fw = new FileWriter("c.txt",true);

        char []chars = {'\n','康','神','开','播','了','？'};
        fw.write(chars,0,7);

        fw.close();

    }
}
