<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Theatre</title>

    <style>
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: linear-gradient(120deg, #0f2027, #203a43, #2c5364);
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .container {
            width: 420px;
            background: #ffffff;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 12px 35px rgba(0,0,0,0.35);
        }

        h2 {
            text-align: center;
            margin-bottom: 25px;
            color: #222;
        }

        label {
            font-weight: bold;
            display: block;
            margin-top: 12px;
            color: #444;
        }

        input, select {
            width: 100%;
            padding: 10px;
            margin-top: 6px;
            font-size: 15px;
            border-radius: 6px;
            border: 1px solid #ccc;
        }

        input[type="submit"] {
            margin-top: 22px;
            background: #ff4757;
            color: white;
            border: none;
            font-size: 16px;
            padding: 12px;
            border-radius: 8px;
            cursor: pointer;
            transition: 0.3s;
        }

        input[type="submit"]:hover {
            background: #e84118;
        }

        .back-link {
            display: block;
            text-align: center;
            margin-top: 15px;
            text-decoration: none;
            color: #2563eb;
            font-weight: bold;
        }

        .back-link:hover {
            text-decoration: underline;
        }
    </style>
</head>

<body>

<div class="container">
    <h2>Add New Theatre</h2>

    <form action="addTheatre" method="post">

        <label>Select City</label>
        <select name="location_id" required>
            <option value="">-- Select City --</option>

            <%
                List<String[]> cities = (List<String[]>) request.getAttribute("cities");
                if (cities != null && !cities.isEmpty()) {
                    for (String[] c : cities) {
            %>
                <option value="<%= c[0] %>"><%= c[1] %></option>
            <%
                    }
                } else {
            %>
                <option value="">No cities found</option>
            <%
                }
            %>
        </select>

        <label>Theatre Name</label>
        <input type="text" name="theatre_name" placeholder="Enter theatre name" required>

        <label>Total Seats</label>
        <input type="number" name="total_seats" placeholder="Enter total seats" required>

        <input type="submit" value="Add Theatre">
    </form>

    <a href="adminDashboard.html" class="back-link"> Back to Dashboard</a>
</div>

        <script>
            
             const params = new URLSearchParams(window.location.search);
    if (params.get("success") === "1") {
        alert("Successfully added");
    }
    
  history.pushState(null, null, location.href);
  window.onpopstate = function () {
      location.href = "adminDashboard.html"; // Back pe home open ho
  };
</script>
</body>
</html>
