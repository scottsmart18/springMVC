package com.davidniu.controller;

import com.davidniu.pojo.User;
import com.sun.org.glassfish.gmbal.ParameterNames;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/user")
public class UserController {
    @GetMapping("/t1")
    public String test1(@RequestParam("username") String name, Model model) {
        System.out.println("接收到的参数 name=" + name);
        //将结果返回给前端
        model.addAttribute("msg", "Hello, " + name + "!");
        //视图跳转
        return "test";
    }
    //前端接收的是一个对象 id name age
    /*
    1. 前端传过来的参数名和对象的属性名保持一致
    2. 前端传过来的参数能够满足类型转换
    3. 前端传过来的参数是通过&连接的
    4. 前端传过来的参数是通过get/post方式提交的
    5. 前端传过来的参数没有嵌套对象
    6. 前端传过来的参数是数组/集合类型
    7. 前端传过来的参数是日期类型
    8. 前端传过来的参数是文件类型
    9. 前端传过来的参数是多级嵌套对象
    10. 前端传过来的参数是集合类型的嵌套对象
    11. 前端传过来的参数是Map类型的嵌套对象
    12. 前端传过来的参数是自定义类型转换器
    13. 前端传过来的参数是使用@InitBinder进行绑定的
    14. 前端传过来的参数是使用@ModelAttribute进行绑定的
    15. 前端传过来的参数是使用JSR-303进行校验的
    16. 前端传过来的参数是使用Spring MVC的格式化注解进行格式化的
    17. 前端传过来的参数是使用Spring MVC的文件上传注解进行上传的
    18. 前端传过来的参数是使用Spring MVC的异步请求注解进行处理的
    19. 前端传过来的参数是使用Spring MVC的拦截器进行处理的
    20. 前端传过来的参数是使用Spring MVC的异常处理注解进行处理的
    21. 前端传过来的参数是使用Spring MVC的国际化注解进行处理的
    22. 前端传过来的参数是使用Spring MVC的缓存注解进行处理的
     */
    @GetMapping("/t2")
    public String test2(User user, Model model) {
        System.out.println("接收到的参数 user=" + user);
        //将结果返回给前端
        model.addAttribute("msg", "Hello, " + user.getName() + "!");
        //视图跳转
        return "test";
    }
    @GetMapping("/t3")
    public String test3(ModelMap map) {
    //将结果返回给前端}
        map.addAttribute("msg", "map : " + map + "!");
        //视图跳转
        return "test";
    }
}
