package com.example.springtutorial;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class testController {

    @GetMapping("/x")
    public String index2()
    {
        return "Hello World";
    }
}
