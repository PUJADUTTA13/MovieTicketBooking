<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<title>Select Showtime</title>
<style>
body{
    font-family:Arial;
    background:linear-gradient(120deg,#141E30,#243B55);
    height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
}
.card{
    background:#fff;
    width:450px;
    padding:30px;
    border-radius:12px;
    box-shadow:0 10px 30px rgba(0,0,0,0.3);
}
h2{text-align:center;}
button{
    width:100%;
    margin-top:20px;
    padding:12px;
    background:#ff4757;
    color:#fff;
    border:none;
    border-radius:8px;
    font-size:16px;
}
</style>
</head>
<body>

<div class="card">
<h2>Select Showtime</h2>

<form action="bookSeats" method="get">
    <input type="hidden" name="theatre_id" value="<%= request.getAttribute("theatre_id") %>">
    <input type="hidden" name="movie_id" value="<%= request.getAttribute("movie_id") %>">

    <select name="showtime_id" required style="width:100%;padding:10px;">
        <option value="">-- Select Date & Time --</option>
        <%
        List<String[]> showtimes = (List<String[]>) request.getAttribute("showtimes");
        if(showtimes != null){
            for(String[] s : showtimes){
        %>
            <option value="<%= s[0] %>">
                <%= s[1] %> | <%= s[2] %> | Seats Available: <%= s[3] %>
            </option>
        <%
            }
        }
        %>
    </select>

    <button type="submit">Next</button>
</form>

</div>
</body>
</html>
