<%-- 
    Document   : staff_EditUser
    Created on : 2023年5月6日, 下午3:46:48
    Author     : user
--%>

<%@page import="ict.bean.UserInfo, java.util.ArrayList" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
        <% UserInfo EditUser = (UserInfo)request.getAttribute("EditUser");%>
        
        
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
         <link rel="stylesheet" href="css/SeniorEditUser.css">
        <link rel="preconnect" href="https://fonts.gstatic.com">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
        <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;600&display=swap" rel="stylesheet">
        <title>Edit Page</title>
        <!-- jQuery UI CSS -->
        <link rel="stylesheet" href="https://ajax.googleapis.com/ajax/libs/jqueryui/1.13.2/themes/smoothness/jquery-ui.css%22%3E">

        <!-- jQuery -->
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.1/jquery.min.js%22%3E"></script>

        <!-- jQuery UI JS -->
        <script src="https://ajax.googleapis.com/ajax/libs/jqueryui/1.13.2/jquery-ui.min.js%22%3E"></script>
        
<!--        <script> 
            $(document).ready(function(){
                alert("happy!!!!!");
            });
            
        </script>-->
        
    </head>
    <body>
         <div class="banner">
            <div class="navbar">
                <img src="img/logo.png" class="logo">
                <ul>
                    <li><a href="staffMain.jsp">Home</a></li>
                    <li><a href="ListAllAccount?action=staffAccount">Account List</a></li>
                    <li><a href="LoginController?action=logout">LogOut</a></li>
                </ul>
            </div>
        <div class="background">
        <div class="shape"></div>
        <div class="shape"></div>
        </div>
             
        <div class="content">
                <br/>
                <br/>
        <form method="get" action="updateMemberAndStaffAccount">
            <input type="hidden" name="action" value="staffEdit" />
            <h3>Edit User</h3>
            <label for="username">
            UserName</label> <input name="username" type="text" value="<%=EditUser.getUsername()%>" readonly/> <br>
            <br>
            <label for="password">Password</label> <input name="password" type="text" value="<%=EditUser.getPassword()%>"/> <br> 
            <br>
            <label for="firstName">First Name</label> <input name="f_Name" type="text" value="<%=EditUser.getFirstName()%>"/> <br>
            <br>
            <label for="lastName">Last Name</label> <input name="l_Name" type="text" value="<%=EditUser.getLastName()%>"/> <br>
            <br>
            <label for="email">Email</label> <input name="email" type="text" value="<%=EditUser.getEmail()%>"/> <br>
            <br>
            <label for="phoneNum">Phone Number</label> <input name="pNum" type="text" value="<%=EditUser.getPhoneNum()%>"/> <br>
            <br>
            <label for="role">Role</label> 
            <div class="box">
                <select name="role" id="role">
                    <option value="member">member</option>
                    <option value="staff">staff</option>               
                </select>
            </div>
            <br>
            <br>
<!--            <input onclick="location.href='ListAllAccount'" type="button" value="Back">-->
            <input type="submit" value="submit"/> <br>
        </form>
        </div>
      </div>
    </body>
</html>
