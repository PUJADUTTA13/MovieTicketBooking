<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<title>Select Movie</title>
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
<h2>Select Movie</h2>

<form action="selectShowtime" method="get">
    <input type="hidden" name="theatre_id" value="<%= request.getAttribute("theatre_id") %>">

    <select name="movie_id" required style="width:100%;padding:10px;">
        <option value="">-- Select Movie --</option>

        <%
        List<String[]> movies = (List<String[]>)request.getAttribute("movies");
        if(movies != null){
            for(String[] m : movies){
        %>
            <option value="<%= m[0] %>"><%= m[1] %></option>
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
