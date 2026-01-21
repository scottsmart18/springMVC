package com.davidniu.config;

import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession();
        //判断什么情况下放行
        if (session.getAttribute("userLoginInfo") != null) {
            return true;
        }
        if (request.getRequestURI().contains("goLogin")){
            return true;
        }
        if (request.getRequestURI().contains("login")){
            return true;
        }
        request.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(request, response);
        //判断什么情况下没有登录
//        if (request.getSession().getAttribute("user") == null) {
//            request.getSession().setAttribute("msg", "没有登录，请先登录");
//            response.sendRedirect("/login");
//            return false;
//        }
        return false;
    }


}
