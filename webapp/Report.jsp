<%-- 
    Document   : Report
    Created on : 2023年5月1日, 下午10:54:20
    Author     : user
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <script type="text/javascript" src="https://www.gstatic.com/charts/loader.js"></script>
        <script type="text/javascript">
          google.charts.load("current", {packages:["corechart"]});
          google.charts.setOnLoadCallback(drawChart);
          function drawChart() {

            var TotalTM = parseInt(document.getElementById("totalTuenMunNum").value);
            var TotalST = parseInt(document.getElementById("totalShaTinNum").value);
            var TotalTY = parseInt(document.getElementById("totalTsingYiNum").value);
            var TotalLWL = parseInt(document.getElementById("totalLeeWaiLeeNum").value);
            var TotalCW = parseInt(document.getElementById("totalChaiWanNum").value);
            
//            alert(TotalTM+" "+TotalST+" "+TotalTY+" "+TotalLWL+" "+TotalCW );
            

            var data = google.visualization.arrayToDataTable([
              ['Task', 'Usage'],
              ['Tuen Mun',TotalTM],
              ['Sha Tin',TotalST],
              ['Tsing Yi',TotalTY],
              ['Lee Wai Lee',TotalLWL],
              ['Chai Wan',TotalCW]
            ]);
            var options = {
              title: 'Venue Usage',
              pieHole: 0.4,
            };

            var chart = new google.visualization.PieChart(document.getElementById('donutchart'));
            chart.draw(data, options);


          }
        </script>
        
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/Report.css">
        <title>Report Page</title>
    </head>
    <body>
        <div class="banner">
            <% 
                String totalTuenMun = (String)request.getAttribute("getTuenMunNum").toString();
                String totalShaTin = (String)request.getAttribute("getShaTinNum").toString();
                String totalTsingYi = (String)request.getAttribute("getTsingYiNum").toString();
                String totalLeeWaiLee = (String)request.getAttribute("getLeeWaiLeeNum").toString();
                String totalChaiWan = (String)request.getAttribute("getChaiWanNum").toString();

            %>
            <input type="hidden" id="totalTuenMunNum" value="<%=totalTuenMun%>"/>
            <input type="hidden" id="totalShaTinNum" value="<%=totalShaTin%>"/>
            <input type="hidden" id="totalTsingYiNum" value="<%=totalTsingYi%>"/>
            <input type="hidden" id="totalLeeWaiLeeNum" value="<%=totalLeeWaiLee%>"/>
            <input type="hidden" id="totalChaiWanNum" value="<%=totalChaiWan%>"/>
            
             <div class="navbar">
                <img src="img/logo.png" class="logo">
                <ul>
                    <li><a href="seniorMain.jsp">Home</a></li>
                    <li><a href="LoginController?action=logout">LogOut</a></li>
                </ul>
            </div>
            
            <div class="content">
                <h1>Report</h1>
                <div id="donutchart" style="width: 900px; height: 500px; margin-left: 25%;"></div>
            </div>
            
        </div>
    </body>
</html>
