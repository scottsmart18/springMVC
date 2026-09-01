package com.davidniu.controller;

import com.alibaba.fastjson.JSON;
import com.davidniu.pojo.User;
import com.davidniu.utils.JsonUtils;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

//@Controller
@RestController
public class UserController {
    @RequestMapping("/j1")
    //@ResponseBody //表示该方法的返回值不是视图名称，而是响应体数据 不走视图解析器 返回字符串
    public String json1()  {
        String str=null;
        try {
            User user = new User("张三", 23, "男");
            //Jackson,ObjectMapper
            ObjectMapper mapper = new ObjectMapper();
            str = mapper.writeValueAsString(user);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return str;
    }

    @RequestMapping("/j2")
    //@ResponseBody //表示该方法的返回值不是视图名称，而是响应体数据 不走视图解析器 返回字符串
    public String json2()  {
        String str=null;
        try {
            List<User> users = new ArrayList<User>();
            User user1 = new User("张三", 23, "男");
            User user2 = new User("李四", 24, "男");
            User user3 = new User("王五", 25, "女");
            User user4 = new User("赵六", 26, "男");
            User user5 = new User("王琦", 27, "女");
            users.add(user1);
            users.add(user2);
            users.add(user3);
            users.add(user4);
            users.add(user5);
            //Jackson,ObjectMapper
//            ObjectMapper mapper = new ObjectMapper();
//            str = mapper.writeValueAsString(users);
            str= JsonUtils.toJson(users);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return str;
    }

    @RequestMapping("/j3")
    //@ResponseBody //表示该方法的返回值不是视图名称，而是响应体数据 不走视图解析器 返回字符串
    public String json3()  {
        String str=null;
        try {

            //Jackson,ObjectMapper
//            ObjectMapper mapper = new ObjectMapper();
//            mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
//
//            Date date = new Date();
//            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//            mapper.setDateFormat(sdf);

//            str = mapper.writeValueAsString(date);
            //str= JsonUtils.toJson(new Date(),"yyyy-MM-dd HH:mm:ss");
            str= JsonUtils.toJson(new Date());
            //str= "写一段话 测试一下";

        } catch (Exception e) {
            e.printStackTrace();
        }
        return str;
    }

    @RequestMapping("/j4")
    //@ResponseBody //表示该方法的返回值不是视图名称，而是响应体数据 不走视图解析器 返回字符串
    public String json4()  {
        String str=null;
        try {
            List<User> users = new ArrayList<User>();
            User user1 = new User("张三", 23, "男");
            User user2 = new User("李四", 24, "男");
            User user3 = new User("王五", 25, "女");
            User user4 = new User("赵六", 26, "男");
            User user5 = new User("王琦", 27, "女");
            users.add(user1);
            users.add(user2);
            users.add(user3);
            users.add(user4);
            users.add(user5);
            //Jackson,ObjectMapper
//            ObjectMapper mapper = new ObjectMapper();
//            str = mapper.writeValueAsString(users);
            str= JSON.toJSONString(users);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return str;
    }

}
