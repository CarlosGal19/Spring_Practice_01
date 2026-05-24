package com.portfolio_your.your_springboot_cv.CV.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/skills")
public class SkillsController {

    @GetMapping("/")
    public String getSkills(Model model) {
        List<String> skills = new ArrayList<String>(List.of("Java", "NestJS", "Python", "SQL", ".NET"));
        model.addAttribute("skills", skills);
        return "skills";
    }
}
