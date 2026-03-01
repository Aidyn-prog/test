package com.example.site.db;

import com.example.site.Product.item;
import lombok.Getter;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;

public class DBmanager {
//    private int id;

   @Getter
   public static ArrayList<item> items = new ArrayList<>();

    static {
        items.add(new item(1,"Mac Book Pro","description",1199.99));
        items.add(new item(2,"Mac Book Pro","description",1499.99));
        items.add(new item(3,"Mac Book Pro","description",1799.99));
        items.add(new item(4,"ASUS tuf Gaming","description",1199.99));
        items.add(new item(5,"HP ProBook","description",1199.99));
        items.add(new item(6,"Lenovo Legion","description",1199.99));
    }

}
