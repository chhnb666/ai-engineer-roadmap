package com.stu.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.StringJoiner;

public class Test4 {
    public static void main(String[] args) {

        ArrayList<String> gdcity = new ArrayList<>();
        ArrayList<String> hncity = new ArrayList<>();
        ArrayList<String> hbcity = new ArrayList<>();
        ArrayList<String> province = new ArrayList<>();

        province.add("广东");
        province.add("湖南");
        province.add("河北");

        gdcity.add("广州");
        gdcity.add("深圳");
        gdcity.add("佛山");

        hncity.add("长沙");
        hncity.add("株洲");
        hncity.add("湘潭");

        hbcity.add("鄂州市");
        hbcity.add("宜昌市");
        hbcity.add("武汉市");

        HashMap<String, ArrayList> map = new HashMap<>();

        map.put(province.get(0),gdcity);
        map.put(province.get(1),hncity);
        map.put(province.get(2),hbcity);

        for (Map.Entry<String, ArrayList> entry : map.entrySet()) {
            String key = entry.getKey();
            ArrayList<String> value = entry.getValue();
            StringJoiner sj = new StringJoiner(",", "", "");
            for (String city : value) {
                sj.add(city);
            }
            System.out.println(key + " = " + sj);
        }

    }
}
