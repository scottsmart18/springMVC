<%--
  Created by IntelliJ IDEA.
  User: david
  Date: 2026/1/18
  Time: 1:12
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <script src="${pageContext.request.contextPath}/statics/js/jquery-3.7.1.js"></script>
    <script>
        $(function(){
        $("#btn").click(function(){
                console.log("按钮被点击了");
        $.post("${pageContext.request.contextPath}/a2",function (data){
                console.log(data);
                var html = "";
                //遍历返回的用户列表数据，构建表格行
                for(let i=0;i<data.length ;i++){
                    html += "<tr>";
                    html += "<td>" + data[i].name + "</td>";
                    html += "<td>" + data[i].age + "</td>";
                    html += "<td>" + data[i].gender + "</td>";
                    html += "</tr>";
                }
                //将构建好的表格行添加到表格主体中
                $("#content").html(html);
                });
            })
        });
    </script>
</head>
<body>

<input type="button" value="获取用户列表" id="btn" >

<table>
    <tr>
        <td>姓名</td>
        <td>年龄</td>
        <td>性别</td>
    </tr>
    <tbody id="content">

    </tbody>
</table>
</body>
</html>
