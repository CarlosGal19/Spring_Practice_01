package com.portfolio_your.your_springboot_cv.CV.controller;

import com.portfolio_your.your_springboot_cv.CV.model.Skill;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/skills")
public class SkillsController {

    private final List<Skill> skills = new ArrayList<Skill>();

    @GetMapping("/")
    public String getSkills(@RequestParam(defaultValue = "") String filter, Model model) {
        List<Skill> filteredSkills = skills.stream()
                .filter(s -> s.getName().toLowerCase().contains(filter.toLowerCase()))
                .toList();
        model.addAttribute("skills", filteredSkills);
        return "skills";
    }

//    YOU CAN INVOKE THIS IN THE TEMPLATE AS skills_2 AND THE METHOD WILL BE EXECUTED AUTOMATICALLY
//    @ModelAttribute(name = "skills_2")
//    public List<Skill> getSkillsList() {
//        return skills;
//    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("new_skill", new Skill());
        return "add_skill";
    }

    @PostMapping("add")
    public String addForm(@ModelAttribute Skill newSkill) {
        skills.add(newSkill);
        return "redirect:/skills/";
    }
}
