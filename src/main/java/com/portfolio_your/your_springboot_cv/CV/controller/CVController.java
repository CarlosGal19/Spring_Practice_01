package com.portfolio_your.your_springboot_cv.CV.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CVController {

    @GetMapping("/")
    public String index() {
        return "index";
    }
}
