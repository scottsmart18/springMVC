package com.davidniu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RestFulController {
    //@RequestMapping("/add/{a}/{b}")
    //@PostMapping("/add/{a}/{b}")
    @RequestMapping(path="/add/{a}/{b}", method= RequestMethod.GET)
    public String test(@PathVariable int a, @PathVariable String b, Model model) {
        String c = a + b;
        model.addAttribute("msg", "结果1是：" + c);
        return "test";
    }
    @PostMapping("/add/{a}/{b}")
    public String test2(@PathVariable int a, @PathVariable String b, Model model) {
        String c = a + b;
        model.addAttribute("msg", "结果2是：" + c);
        return "test";
    }

}
