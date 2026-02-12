<%-- 
    Document   : register
    Created on : 2023年4月8日, 下午2:25:38
    Author     : tony
--%>

<%@ page import="java.sql.*" %>  
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
//if(session.getAttribute("login")!=null) //check login session user not access or back to register.jsp page
//{
//	response.sendRedirect("welcome.jsp");
//}

%>


<!DOCTYPE html>
<html>

<head>

	
	

	<link rel="stylesheet" href="css/main.css">
	<link rel="stylesheet" href="css/login-register.css">
	<!-- javascript for registeration form validation-->
	<script>	
	
		function validate()
		{
			var first_name= /^[a-z A-Z]+$/; //pattern allowed alphabet a-z or A-Z 
			var last_name= /^[a-z A-Z]+$/; //pattern allowed alphabet a-z or A-Z 
			var email_valid= /^[\w\d\.]+\@[a-zA-Z\.]+\.[A-Za-z]{1,4}$/; //pattern valid email svalidation
			var password_valid=/^[A-Z a-z 0-9 !@#$%&*()_<>]{6,20}$/; //pattern password allowed A to Z, a to z, 0-9, !@#$%&*()<> charecter 
			
//                        var pNum_valid = /^[0-9]{8}$/;
        
                        var fname = document.getElementById("fname"); //textbox id fname
                        var lname = document.getElementById("lname"); //textbox id lname
                        var email = document.getElementById("email"); //textbox id email
                        var password = document.getElementById("password"); //textbox id password
                        var uname = document.getElementById("uname"); //textbox username
                        var pNum = document.getElementById("pNum"); //textbox phoneNum
                       
			if(uname.value=='') 
            {
				alert("Enter Valid Username....!");
                                uname.focus();
                                uname.style.background = '#f08080';
                                return false;                    
            }           if(!password_valid.test(password.value) || password.value=='') 
            {
				alert("Password Must Be 6 to 20 and allowed !@#$%&*()_<> character");
                                password.focus();
                                password.style.background = '#f08080';
                                return false;                    
            }    
			if(!first_name.test(fname.value) || fname.value=='') 
            {
				alert("Enter Firstname Alphabet Only....!");
                                fname.focus();
                                fname.style.background = '#f08080';
                                return false;                    
            }
			if(!last_name.test(lname.value) || lname.value=='') 
            {
				alert("Enter Lastname Alphabet Only....!");
                                lname.focus();
                                lname.style.background = '#f08080';
                                return false;                    
            }
//            		if(pNum_valid.test(pNum.value) || pNum.value=='') 
//            {
//				alert("Enter Valid Phone Number....!");
//                                pNum.focus();
//                                pNum.style.background = '#f08080';
//                                return false;                    
//            }
			if(!email_valid.test(email.value) || email.value=='') 
            {
				alert("Enter Valid Email....!");
                                email.focus();
                                email.style.background = '#f08080';
                                return false;                    
            }
	    
        }
		
	</script>	

</head>

<body>

    <div class="main-content">

        <form action="RegisterController" class="form-register" method="post" onsubmit="return validate();">

            <div class="form-register-with-email">

                <div class="form-white-background">

                    <div class="form-title-row">
                        <h1>Register</h1>
                    </div>
			   		
					<%
					if(request.getAttribute("successMsg")!=null)
					{%>
                                            <p style="color:green">
						<%out.println(request.getAttribute("successMsg"));%>
                                            </p>
					<%}if(request.getAttribute("failMsg")!=null){ %>
                                            <p style="color:red">
                                                <%out.println(request.getAttribute("failMsg")); %>
                                            </p>
                                        <%}%>
				
				
				   
				   </br>
                    <div class="form-row">
                        <label>
                            <span>Username</span>
                            <input type="text" name="txt_username" id="uname" placeholder="enter username">
                        </label>
                    </div>
                    <div class="form-row">
                     <label>
                            <span>Password</span>
                            <input type="password" name="txt_password" id="password" placeholder="enter password">
                        </label>
                    </div>
                    <div class="form-row">
                        <label>
                            <span>Firstname</span>
                            <input type="text" name="txt_firstname" id="fname" placeholder="enter firstname">
                        </label>
                    </div>
                    <div class="form-row">
                        <label>
                            <span>Lastname</span>
                            <input type="text" name="txt_lastname" id="lname" placeholder="enter lastname">
                        </label>
                    </div>
                                   
                    <div class="form-row">
                        <label>
                            <span>Phone Number</span>
                            <input type="text" name="txt_phoneNum" id="pNum" placeholder="enter phone number">
                        </label>
                    </div>

                   <div class="form-row">
                        <label>
                            <span>Email</span>
                            <input type="text" name="txt_email" id="email" placeholder="enter email">
                        </label>
                    </div>

                            <input type="submit" name="btn_register" value="Register">
					
                </div>
				
                <a href="login.jsp" class="form-log-in-with-existing">Already have an account? <b> Login here </b></a>

            </div>
                                    <input type="hidden" name="action" value="isMember" />
        </form>

    </div>

</body>

</html>