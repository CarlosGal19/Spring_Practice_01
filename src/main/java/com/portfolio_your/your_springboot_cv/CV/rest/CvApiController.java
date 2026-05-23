package com.portfolio_your.your_springboot_cv.CV.rest;

import com.portfolio_your.your_springboot_cv.CV.model.Person;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CvApiController {

    @GetMapping("/person")
    public Person getPerson() {
        return new Person("Carlos", "Galindo", "Software engineer");
    }
}
