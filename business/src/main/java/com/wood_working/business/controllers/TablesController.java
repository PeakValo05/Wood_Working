package com.wood_working.business.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.wood_working.business.repositories.TableStyleRepository;

@Controller     
public class TablesController {

        private final TableStyleRepository tableStyleRepository;

    public TablesController(TableStyleRepository tableStyleRepository) {
        this.tableStyleRepository = tableStyleRepository;
    }

    @RequestMapping("/customtables")
    public String showTables(Model model) {

        model.addAttribute("tableStyles", tableStyleRepository.findAll());

        
        return "tables";
    }
}
