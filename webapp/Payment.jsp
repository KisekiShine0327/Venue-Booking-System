<%-- 
    Document   : Payment
    Created on : 2023年5月6日, 下午3:18:14
    Author     : s1919
--%>

<%@page import="java.util.ArrayList, ict.bean.*, ict.db.*" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/Payment.css">
        <title>Handle Payment Page</title>
        

        
    </head>
    <body>
        <div class="banner">
            <div class="navbar">
            <img src="img/logo.png" class="logo">
            <ul>
                <li><a href="welcome.jsp">Home</a></li>
                <li><a href="personalAccount.jsp">My Account</a></li>
                <li><a href="LoginController?action=logout">LogOut</a></li>
            </ul>
             <div class="background">
        <div class="shape"></div>
        <div class="shape"></div>
        </div>
        </div>
        <%
//            ArrayList<venueGuest> guestList  = (ArrayList<venueGuest>)request.getAttribute("bGuestEdit");
            String b_id = (String)request.getAttribute("bid_toPayment");
            String costStr = (String)request.getAttribute("cost_toPayment");
            int cost = Integer.parseInt(costStr);

            out.println("<h1 style='width:50%'>Handle Booking Payment</h1>");
            
        %>
        <div class="content">
                <br/>
                <br/>
        <form method="post" action="EditBooking">
            <h3>Payment</h3>
            <input type="hidden" name="action" id="action" value="pay">
            
            <p style="color:red">				   		
                <%
                    if(request.getAttribute("errorMsg_payment")!=null){
                        out.println(request.getAttribute("errorMsg_payment"));  
                    }
                %>
            </p>              
            
  
                <label for="b_id">Booking ID</label> 
                <input name="b_id" id="b_id" type="text" value="<%= b_id %>" style="background-color:gray;" readonly="true" /><br> 
                <br>
  
            
     
                <label for="pAmount">Amount</label> 
                <input name="pAmount" id="pAmount" type="number" value="<%= cost %>" style="background-color:gray;" readonly="true" /><br>
                <br>

                <label>Payment Method:</label> 
                <br>
                <label>VISA</label><img src="img/visa.png" width="70" height="50"><input name="gEmail" id="pMethod" type="radio" value="visa" required="true" />
                <label>Master Card</label><img src="img/MasterCard.png" width="70" height="50"><input name="gEmail" id="pMethod" type="radio" value="credit_card" required="true" /><br>
                    <br>
            
                    <label for="pPay">Pay</label> 
                    <input name="pPay" id="pPay" type="number" required="true" /><br>
                    <br>
                    <br>
            
                <label>
                    <input type="submit" value="Pay" />  
                </label> 
            
        </form>
        </div>
        </div>
    </body>
</html>
