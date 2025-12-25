<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<title>My Bookings</title>
<style>
body{
    font-family:Arial;
    background:#f4f6fb;
    padding:40px;
}
h2{
    text-align:center;
    margin-bottom:30px;
}
table{
    width:100%;
    border-collapse:collapse;
    background:#fff;
    box-shadow:0 10px 25px rgba(0,0,0,0.1);
}
th, td{
    padding:12px;
    border-bottom:1px solid #ddd;
    text-align:center;
}
th{
    background:#ff4757;
    color:white;
}
.status{
    color:green;
    font-weight:bold;
}
.back{
    display:block;
    margin:30px auto;
    width:200px;
    text-align:center;
    padding:12px;
    background:#1f2533;
    color:white;
    text-decoration:none;
    border-radius:25px;
}
</style>
</head>
<body>

<h2>My Bookings</h2>

<table>
<tr>
    <th>Booking ID</th>
    <th>Movie</th>
    <th>Theatre</th>
    <th>Date</th>
    <th>Time</th>
    <th>Seats</th>
    <th>Status</th>
</tr>

<%
List<String[]> bookings = (List<String[]>) request.getAttribute("bookings");

if(bookings != null && !bookings.isEmpty()){
    for(String[] b : bookings){
%>
<tr>
    <td><%= b[0] %></td>
    <td><%= b[1] %></td>
    <td><%= b[2] %></td>
    <td><%= b[3] %></td>
    <td><%= b[4] %></td>
    <td><%= b[5] %></td>
    <td class="status"><%= b[6] %></td>
</tr>
<%
    }
} else {
%>
<tr>
    <td colspan="7">No bookings found!!</td>
</tr>
<%
}
%>

</table>

<a href="userDashboard.jsp" class="back">Back to Dashboard</a>

</body>
</html>
