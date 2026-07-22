package com.stu.mycollection.a03mygenerics;

import java.util.Arrays;

/*
当我在编写一个类的时候，如果不确定类型，那么这个类可以定义为泛型类
 */
public class MyArrayList<E> {

    Object [] obj = new Object[10];
    int size;//长度

    public boolean add(E e){
        obj[size] = e;
        size++;
        return true;
    }

    public E get(int index){
        return (E)obj[index];
    }

    @Override
    public String toString() {
        return Arrays.toString(obj);
    }
}
