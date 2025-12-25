import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/register")  // matches the form action in your HTML
public class register extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        // Get form parameters
        String name = req.getParameter("fullname");
        String email = req.getParameter("email");
        String city = req.getParameter("city");
        String password = req.getParameter("password");
        String confirm = req.getParameter("confirm");

        // Password match check
        if (!password.equals(confirm)) {
            pw.println("<h2 style='color:red;text-align:center;margin-top:50px;'>Password and Confirm Password do not match!</h2>");
            pw.println("<p style='text-align:center;'><a href='register.html'>Go Back to Registration</a></p>");
            return;
        }

        Connection con = null;
        PreparedStatement ps = null;

        try {
            // Load Oracle JDBC Driver
            Class.forName("oracle.jdbc.driver.OracleDriver");

            // Connect to database
            con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:XE", "system", "manager"
            );

            // SQL insert using PreparedStatement to prevent SQL injection
            String sql = "INSERT INTO users (name,email,city,password) VALUES (?, ?, ?, ?)";
            ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, city);
            ps.setString(4, password);

            int x = ps.executeUpdate();

            if (x > 0) {
                // Registration success page
                pw.println("<!DOCTYPE html>");
                pw.println("<html lang='en'>");
                pw.println("<head>");
                pw.println("<meta charset='UTF-8'>");
                pw.println("<title>Registration Successful | Movie Booking</title>");
                pw.println("<style>");
                pw.println("body { display:flex; justify-content:center; align-items:center; height:100vh;");
                pw.println("background: url('https://images.unsplash.com/photo-1524985069026-dd778a71c7b4') no-repeat center/cover;");
                pw.println("background-size: cover; font-family: 'Poppins', sans-serif;}");
                pw.println(".box { background: rgba(0,0,0,0.7); color:white; padding:40px; border-radius:20px; text-align:center; }");
                pw.println(".box a { text-decoration:none; background:#e63946; color:white; padding:12px 25px; border-radius:25px; font-weight:600; display:inline-block; margin-top:20px;}");
                pw.println(".box a:hover { background:#b5172f; }");
                pw.println("</style>");
                pw.println("<script>");
                pw.println("history.pushState(null, null, location.href);");
                pw.println("window.onpopstate = function () { location.href = 'index.html'; };");
                pw.println("</script>");
                pw.println("</head>");
                pw.println("<body>");
                pw.println("<div class='box'>");
                pw.println("<h1>🎬 Registration Successful!</h1>");
                pw.println("<p>Welcome " + name + "! Your account has been created successfully.</p>");
                pw.println("<a href='login.html'>Go to Login Page</a>");
                pw.println("</div>");
                pw.println("</body>");
                pw.println("</html>");
            } else {
                pw.println("<h2 style='color:red;text-align:center;margin-top:50px;'>Registration Failed!</h2>");
                pw.println("<p style='text-align:center;'><a href='register.html'>Try Again</a></p>");
            }

        } catch (SQLException e) {
            // Handles duplicate email (primary key) or other SQL errors
            if (e.getErrorCode() == 1) { // unique constraint violation
                pw.println("<h2 style='color:red;text-align:center;margin-top:50px;'>Email already registered!</h2>");
                pw.println("<p style='text-align:center;'><a href='register.html'>Try Again</a></p>");
            } else {
                pw.println("<h3 style='color:red;text-align:center;margin-top:50px;'>SQL Error: " + e.getMessage() + "</h3>");
            }
        } catch (Exception e) {
            pw.println("<h3 style='color:red;text-align:center;margin-top:50px;'>Error: " + e.getMessage() + "</h3>");
        } finally {
            // Close resources
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
}
