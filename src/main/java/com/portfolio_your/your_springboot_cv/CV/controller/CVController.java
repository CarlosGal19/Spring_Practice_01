package com.portfolio_your.your_springboot_cv.CV.controller;

import com.portfolio_your.your_springboot_cv.CV.model.Person;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("cv/")
public class CVController {

    @GetMapping({"", "/index", "/home"})
    public String index(Model model) {
        Person person = new Person("Carlos", "Galindo", "Developer");
        model.addAttribute("name", "Galindo");
        model.addAttribute("person", person);
        return "index";
    }

//    @GetMapping("/test")
//    public String test() {
//        return "test";
//    }
}
