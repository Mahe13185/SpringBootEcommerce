package com.ecommerce.SpringBoot_Ecommerce.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/")
    public String display(){
        return "Hello World";
    }
}
