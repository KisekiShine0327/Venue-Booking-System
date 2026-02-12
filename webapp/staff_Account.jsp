<%-- 
    Document   : staff_Account
    Created on : 2023年5月6日, 下午3:19:08
    Author     : user
--%>

<%@page import="ict.bean.UserInfo, java.util.ArrayList" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/AccountList.css">
        <script>
		
		function myFunction(){
                    var input, filter, table, tr, td, i, txtValue;
                    input = document.getElementById("myInput");
                    filter = input.value.toUpperCase();
                    table = document.getElementById("myTable");
                    tr = table.getElementsByTagName("tr");
                    
                    for (i = 0; i < tr.length; i++) {
                    td = tr[i].getElementsByTagName("td")[0];
                    
                    if (td) {
                      txtValue = td.textContent || td.innerText;
                      if (txtValue.toUpperCase().indexOf(filter) > -1) {
                        tr[i].style.display = "";
                      } else {
                        tr[i].style.display = "none";
                      }
                    }       
                  }
		}
			
	</script>
        
        <style type="text/css">
            .aBtn{
                text-decoration: none;

                color: #f4e603;
                background:  #0066cc;
                cursor: pointer;
                text-align: center;
                border-radius: 2px;
                box-shadow: 0 0 0 2px rgba(0,0,0,.2), 0 3px 8px 0 rgba(0,0,0,.15);
                
            }
            

            .aBtn:not(:disabled):hover,
            .aBtn:not(:disabled):focus {
              outline: 0;
              color: #0066cc;
              background:  #f4e603;
              box-shadow: 0 0 0 2px rgba(0,0,0,.2), 0 3px 8px 0 rgba(0,0,0,.15);
            }

            .aBtn:disabled {
              filter: saturate(0.2) opacity(0.5);
              -webkit-filter: saturate(0.2) opacity(0.5);
              cursor: not-allowed;
            }
        </style>
        
        <title>Account List</title>
    </head>
    
<body>
    <div class="banner">
        <div class="navbar">
            <a href="staffMain.jsp"><img src="img/logo.png" class="logo"></a>
                <ul>
                    <li><a href="staffMain.jsp">Home</a></li>
                    <li><a href="ListAllAccount?action=staffAccount">Account List</a></li>
                    <li><a href="LoginController?action=logout">LogOut</a></li>
                </ul>
         </div>
    
        <%
            
            ArrayList<UserInfo> userinfos = (ArrayList<UserInfo> )request.getAttribute("userinfos");
                    out.println("<div class='container'>");
                    out.println("<h1>Account List</h1>");
                    out.print("<input type='text' id='myInput' onkeyup='myFunction()' class='input-search' placeholder='UserName to Search...'>");
                    out.println("<table id='myTable'>");
                    out.println("<thead>");
                    out.println("<tr>");
                    out.println("<th>UserName</th>  <th> Password</th><th> FirstName</th><th> LastName</th><th> Email</th><th> PhoneNum</th><th> Role</th><th> Status</th><th> Option</th><th>Delete</th><th>Edit</th>");
                    out.println("</tr>");
                    out.println("</thead>");
                    out.print("<tbody>");
	  // loop through the customer array to display each customer record
                    for (int i = 0; i < userinfos.size(); i++) {
                        UserInfo c = userinfos.get(i);
                        out.println("<tr>");
                        out.println("<td>" + c.getUsername()+ "</td>");
                        out.println("<td>" + c.getPassword() + "</td>");
                        out.println("<td>" + c.getFirstName() + "</td>");
                        out.println("<td>" + c.getLastName() + "</td>");
                        out.println("<td>" + c.getEmail() + "</td>");
                        out.println("<td>" + c.getPhoneNum() + "</td>");
                        out.println("<td>" + c.getRole() + "</td>");
                        out.println("<td>" + c.getStatus() + "</td>");
                        out.println("<td><a class='aBtn' href=\"SeniorHandleUser?action=changeStatus&username="+c.getUsername()+"&status="+ c.getStatus() +"\">Disable/Enable</a></td>");
                        
                        out.println("<td><a class='aBtn' href=\"SeniorHandleUser?action=Userdelete&username="+c.getUsername()+"\">Delete</a></td>");
                        
                        out.println("<td><a class='aBtn' href=\"SeniorHandleUser?action=UsergetEditUser&username="+c.getUsername()+"\">Edit</a></td>");
                        out.println("</tr>");
                    }
                    out.print("</tbody>");
                    out.println("</table>");
                    out.println("</br>");
                    %>
                    <input onclick="location.href='staffMain.jsp'" class="backButton" type="button" value="Back">
                    <%out.println("</div>");
        %>
        
    </div>
    </body>
</html>
