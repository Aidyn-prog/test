package com.example.site.Controler;

import com.example.site.db.DBmanager;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class itemsControl {

    @GetMapping(value = "/")
    public String getMain(Model model){
        model.addAttribute("items", DBmanager.getItems());
        return "main";
    }
}
