package com.stu.mycharstream1;

import java.io.*;

public class CharStreamDemo5 {
    static void main(String[] args) throws IOException {

        File src = new File("E:\\aaa");
        File dest = new File("E:\\aab");

        copydir(src,dest);
    }

//    作用：复制文件夹
//    参数1；数据源
//    参数2：目的地
    private static void copydir(File src, File dest) throws IOException {
        dest.mkdirs();

        File[] files = src.listFiles();

        for (File file : files) {
            if (file.isFile()) {
                FileInputStream fis = new FileInputStream(file);
                FileOutputStream fos = new FileOutputStream(new File(dest,file.getName()));

                byte [] bytes = new byte[1024];
                int len;
                while((len = fis.read(bytes)) != -1){
                    fos.write(bytes,0,len);
                }

                fos.close();
                fis.close();
            }else{
                copydir( file, new File(dest,file.getName()));
            }
        }

    }
}
