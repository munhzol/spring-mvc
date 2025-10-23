package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.service.AddService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class AddController {
    @RequestMapping("/add")
    @ResponseBody
    public ModelAndView add(@RequestParam("word1") String a, @RequestParam("word2") String b,
            HttpServletRequest request, HttpServletResponse response) {

        AddService aService = new AddService();

        String result = aService.con(a, b);

        ModelAndView mv = new ModelAndView();
        mv.setViewName("result");
        mv.addObject("result", result);
        mv.setViewName("view.jsp");
        return mv;

    }
}
