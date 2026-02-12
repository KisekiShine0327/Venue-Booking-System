<%-- 
    Document   : personalAccount
    Created on : 2023年4月25日, 下午2:09:40
    Author     : tony
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/PersonalAccount.css">
        <link rel="preconnect" href="https://fonts.gstatic.com">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
        <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;600&display=swap" rel="stylesheet">
        <title>Personal Account Page</title>
    </head>
    <body>
        
        <jsp:useBean id="userInfo" scope="session" class="ict.bean.UserInfo" />
        <div class="banner">
            <div class="navbar">
                <img src="img/logo.png" class="logo">
                <ul>
                    <li><a href="welcome.jsp">Home</a></li>
                    <li><a href="personalAccount.jsp">My Account</a></li>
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
                <form method="get" action="updatePersonalAccount">
                    <h3>Your Account Detail</h3>
                    <label for="username">UserName</label>
                    <input name="username" type="text" value="<%=userInfo.getUsername()%>" readonly/> <br>
                    <br>
                    <label for="password">Password</label>
                    <input name="password" type="text" value="<%=userInfo.getPassword()%>"/> <br> 
                    <br>
                    <label for="firstName">First Name</label>
                    <input name="f_Name" type="text" value="<%=userInfo.getFirstName()%>"/> <br>
                    <br>
                    <label for="lastName">Last Name</label>
                    <input name="l_Name" type="text" value="<%=userInfo.getLastName()%>"/> <br>
                    <br>
                    <label for="email">Email</label>
                    <input name="email" type="text" value="<%=userInfo.getEmail()%>"/> <br>
                    <br>
                    <label for="phoneNum">Phone Number</label>
                    <input name="pNum" type="text" value="<%=userInfo.getPhoneNum()%>"/> <br>
                    <br>
                    <input type="submit" value="Edit"/> <br>
                </form>
            </div>
        </div>
    </body>
</html>
