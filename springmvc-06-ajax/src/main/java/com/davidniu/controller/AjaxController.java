package com.davidniu.controller;

import com.davidniu.pojo.User;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@RestController
public class AjaxController {
    @RequestMapping("/t1")
    public String testAjax() {
        return "Hello, this is a response from the server!";
    }
    @RequestMapping("/a1")
    public void a1(String name, HttpServletResponse response) throws IOException {
        System.out.println("a1: name:" + name);
        if("davidniu".equals(name)) {
            response.getWriter().print("true");
        } else {
            response.getWriter().print("false");
        }
    }
    @RequestMapping("/a2")
    public List<User> a2() {
        System.out.println("a2 invoked...");
        List<User> userList = new ArrayList<User>();
        userList.add(new User("牛力", 18, "男"));
        userList.add(new User("张三", 28, "女"));
        userList.add(new User("李四", 38, "男"));
        return userList;
    }

    @RequestMapping("/a3")
    public String a3(String name,String pwd) {
        System.out.println("a3 invoked...");
        String msg = "";
        if(name != null) {
            if ("admin".equals(name)) {
                msg = "ok";
            } else {
                msg = "用户名错误！";
            }
        }
        if(pwd != null) {
            if ("123456".equals(pwd)) {
                msg = "ok";
            } else {
                msg = "密码错误！";
            }
        }
        return msg;
    }
}
