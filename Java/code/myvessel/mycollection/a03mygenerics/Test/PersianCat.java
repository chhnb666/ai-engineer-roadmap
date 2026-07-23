package com.stu.mycollection.a03mygenerics.Test;

public class PersianCat extends  Cat{
    public PersianCat(int age, String name) {
        super(age, name);
    }

    @Override
    public void eat(int a, String b) {
        System.out.println("一只叫" + b +"的，" + a +"岁的波斯猫，正在吃小饼干");
    }
}
