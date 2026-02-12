<%-- 
    Document   : loginError
    Created on : 2023年4月21日, 下午9:16:57
    Author     : s1919
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <% out.println("<a href=\"" + request.getContextPath() + "/LoginController\">Login again</a>"); %>
    </body>
</html>
