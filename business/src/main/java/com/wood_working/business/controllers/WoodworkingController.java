package com.wood_working.business.controllers;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WoodworkingController {


    @GetMapping("/")
    public String getWoodworkingPage(Model model) {



        return "woodworking";
    }
    
}
