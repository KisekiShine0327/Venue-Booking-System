<%-- 
    Document   : login
    Created on : 2023年4月8日, 下午2:14:37
    Author     : tony
--%>

<%@ page import="java.sql.*" %>  
<%@page contentType="text/html" pageEncoding="UTF-8"%>



<!DOCTYPE html>
<html>
<head>
	<link rel="stylesheet" href="css/main.css">
	<link rel="stylesheet" href="css/login-register.css">
        
	<script>
		
		function validate()
		{
			var uname = document.myform.txt_uname;
			var password = document.myform.txt_password;
				
			if (uname.value == null || uname.value == "") //check email textbox not blank
			{
				window.alert("please enter your user name!"); //alert message
				uname.style.background = '#f08080';
				uname.focus();
				return false;
			}
			if (password.value == null || password.value == "") //check password textbox not blank
			{
				window.alert("please enter password!"); //alert message
				password.style.background = '#f08080'; 
				password.focus();
				return false;
			}
		}
			
	</script>
</head>

<body>
    <%
        
    %>
    

    <div class="main-content">
        
        <form class="form-register" method="post" name="myform" onsubmit="return validate();" action="LoginController">
            <div class="navbar">

            </div>
            <div class="navbar">

            </div>
            <div class="form-register-with-email"> 
                <div class="form-white-background">
                    <div class="form-title-row">
                        <h1>Login</h1>
                    </div>	
                        <p style="color:red">				   		
                        <%
                            if(request.getAttribute("errorMsg")!=null){
                                out.println(request.getAttribute("errorMsg"));  //error message for email or password 
                            }
                        %>
                        </p>   
			</br>

                    <div class="form-row">
                        <label>
                            <span>Username</span>
                            <input type="text" name="txt_uname" id="uname" placeholder="enter your user name">
                        </label>
                    </div>

                    <div class="form-row">
                        <label>
                            <span>Password</span>
                            <input type="password" name="txt_password" id="password" placeholder="enter your password">
                        </label>
                    </div>
                        
                    <input type="hidden" name="action" value="authenticate" />
                    <input type="submit" name="btn_login" value="Login">
                    
                </div>

                <a href="register.jsp" class="form-log-in-with-existing">You Don't have an account? <b> Register here </b></a>

            </div>
        </form>
              
                        
    </div>

                        
                        
                        
</body>

</html>

