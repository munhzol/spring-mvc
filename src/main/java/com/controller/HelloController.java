package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {

    // @RequestMapping("/hello")
    // @ResponseBody
    // public String sayHello() {
    //     return "Hello Spring MVC!";
    // }

    @RequestMapping("/hello")
    @ResponseBody
    public String hello(
            @RequestParam("name") String name,
            @RequestParam("age") String age) {

        return "Hello " + name + "! Your age is " + age;
    }

}