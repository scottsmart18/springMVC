package com.davidniu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@Controller
public class ModelTest1 {
    @RequestMapping("/m1/t1")
    public String test1(Model model, HttpServletRequest request, HttpServletResponse response) {
        model.addAttribute("msg", "ModelTest1");
        //未加试图解析器的情况
        //url未变 说明用了转发 forward
        //return "/WEB-INF/jsp/test.jsp";
        //return "forward:/WEB-INF/jsp/test.jsp";
        //加了试图解析器的情况 默认是转发 forward 如果是重定向 redirect 则url会变
        HttpSession session = request.getSession();
        System.out.println("session id: " + session.getId());
        return "redirect:/a.jsp";
    }
}
