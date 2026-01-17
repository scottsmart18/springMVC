<%--
  Created by IntelliJ IDEA.
  User: david
  Date: 2026/1/16
  Time: 1:24
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <script src="${pageContext.request.contextPath}/statics/js/jquery-3.7.1.js"></script>
    <script>
        function a(){
        $.post({
            url:"${pageContext.request.contextPath}/a1",
            data:{"name":$("#username").val()},
            success:function (data,status){
                alert(data);
                console.log("status="+status);
            },
            error:function (){
                alert("请求失败");
            }
        })
        }
    </script>
</head>
<body>
<%--失去焦点的时候，发起一个请求(携带信息)到后台 --%>
用户名：<input type="text" id="username" onblur="a()">
</body>
</html>
