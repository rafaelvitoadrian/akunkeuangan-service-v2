package com.vito.akunkeuangan.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AdminController {
    @RequestMapping({"/admin"})
    public String admin(@RequestParam(name = "Path", required = false, defaultValue = "/") String path, Model model) {
        model.addAttribute("path", path);
        return "admin";
    }
}
