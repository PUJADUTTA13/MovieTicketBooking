<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<title>Select Theatre</title>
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
<h2>Select Theatre</h2>

<form action="selectMovie" method="get">
    <select name="theatre_id" required style="width:100%;padding:10px;">
        <option value="">-- Select Theatre --</option>

        <%
        List<String[]> theatres = (List<String[]>)request.getAttribute("theatres");
        if(theatres != null){
            for(String[] t : theatres){
        %>
            <option value="<%= t[0] %>"><%= t[1] %></option>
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
