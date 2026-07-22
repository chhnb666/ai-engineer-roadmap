package com.stu.mycollection.a03mygenerics.Test;

import java.util.ArrayList;

public class Test1 {
    static void main(String[] args) {

        LiHuaCat liHuaCat = new LiHuaCat(2,"妍妍");
        PersianCat persianCat = new PersianCat(1,"妍妍");
        Husky husky = new Husky(1,"妍妍");
        Teddy teddy =new Teddy(3,"妍妍");

        ArrayList<Animal> a = new ArrayList<>();
        a.add(liHuaCat);
        a.add(persianCat);
        a.add(husky);
        a.add(teddy);

        keepPet(a);
    }

    public static  void  keepPet(ArrayList<? extends Animal> list ){
        for (Animal animal : list) {
            animal.eat(animal.getAge(), animal.getName());
        }
    }
}
