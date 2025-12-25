import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/adminLogin")
public class adminLogin extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE", "system", "manager"
            );

            PreparedStatement ps = con.prepareStatement(
                "SELECT name FROM admin WHERE email=? AND password=?"
            );
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String username = rs.getString("name");
                
                // create session
                HttpSession session = req.getSession();
                session.setAttribute("username", username);

                // redirect directly to admin dashboard
                res.sendRedirect("adminDashboard.html");

            } else {
                out.println("<h2 style='color:red;text-align:center;margin-top:80px;'>Invalid Email or Password</h2>");
                out.println("<p style='text-align:center;'><a href='adminLogin.html'>Try Again</a></p>");
            }

            con.close();

        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
