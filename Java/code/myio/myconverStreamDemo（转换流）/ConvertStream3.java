package com.stu.myconverStreamDemo1;

import java.io.*;
import java.nio.charset.Charset;

public class ConvertStream3 {
    static void main(String[] args) throws IOException {


        BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream("b1.txt"), Charset.forName("GBK")));

        String str;

        while ((str = br.readLine()) != null){
            System.out.println(str);
        }
        br.close();
    }
}
