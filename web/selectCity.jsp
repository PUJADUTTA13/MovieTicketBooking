<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<title>Select City</title>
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
    width:400px;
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
<h2>Select City</h2>

<form action="selectTheatre" method="get">
    <select name="city_id" required style="width:100%;padding:10px;">
        <option value="">-- Select City --</option>

        <%
        List<String[]> cities = (List<String[]>)request.getAttribute("cities");
        if(cities!=null){
            for(String[] c : cities){
        %>
            <option value="<%= c[0] %>"><%= c[1] %></option>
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
