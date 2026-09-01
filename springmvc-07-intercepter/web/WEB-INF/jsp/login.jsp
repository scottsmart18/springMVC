<%--
  Created by IntelliJ IDEA.
  User: david
  Date: 2026/1/20
  Time: 10:15
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>Login Page 登录页面</h1>
<form action="${pageContext.request.contextPath}/user/login" method="post">
    用户名: <input type="text" name="username"><br>
    密  码: <input type="password" name="password"><br>
    <input type="submit" value="提交">
</form>

</body>
</html>
