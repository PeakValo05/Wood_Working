package com.wood_working.business.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller     
public class TablesController {

    @RequestMapping("/customtables")
    public String showTables() {
        return "tables";
    }
}
